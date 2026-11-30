package test;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import software.ulpgc.pathfinder.GraphContainer;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class GraphContainerEdgeCasesTest {
	private GraphContainer container;

	@BeforeEach
	void setUp() {
		Graph<String, DefaultEdge> graph = new SimpleWeightedGraph<>(DefaultEdge.class);
		graph.addVertex("A");
		graph.addVertex("B");
		graph.addVertex("AISLADO");
		graph.addEdge("A", "B");
		graph.setEdgeWeight("A", "B", 1.0);
		container = new GraphContainer(graph);
	}

	@Test
	void pathWeightThrowsWhenVertexDoesNotExist() {
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "Z"));
	}

	@Test
	void shortestPathThrowsWhenSourceDoesNotExist() {
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("Z", "A"));
	}

	@Test
	void shortestPathThrowsWhenNoPathExists() {
		assertThrows(IllegalArgumentException.class, () -> container.shortestPathBetween("A", "AISLADO"));
	}

	@Test
	void pathWeightThrowsWhenNoPathExists() {
		assertThrows(IllegalArgumentException.class, () -> container.pathWeightBetween("A", "AISLADO"));
	}
}