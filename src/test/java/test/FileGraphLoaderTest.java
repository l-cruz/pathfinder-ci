package test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.pathfinder.FileGraphLoader;
import software.ulpgc.pathfinder.GraphContainer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FileGraphLoaderTest {
	@TempDir
	Path tempDir;

	@Test
	void loadsValidGraphFromFile() throws IOException {
		Path file = write("A,B,1.0", "B,C,2.0", "A,D,4.0", "C,D,1.0");
		GraphContainer graph = new FileGraphLoader(file.toFile()).load();
		assertEquals(List.of("A", "B", "C"), graph.shortestPathBetween("A", "C"));
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void skipsInvalidLines() throws IOException {
		Path file = write("A,B,1.0", "linea invalida", "B,C,no-es-numero", "B,C,2.0");
		GraphContainer graph = new FileGraphLoader(file.toFile()).load();
		assertEquals(3.0, graph.pathWeightBetween("A", "C"));
	}

	@Test
	void throwsWhenFileDoesNotExist() {
		File missing = tempDir.resolve("no-existe.csv").toFile();
		assertThrows(IOException.class, () -> new FileGraphLoader(missing).load());
	}

	private Path write(String... lines) throws IOException {
		Path file = tempDir.resolve("graph.csv");
		Files.write(file, List.of(lines));
		return file;
	}
}