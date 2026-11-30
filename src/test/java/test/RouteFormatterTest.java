package test;

import org.junit.jupiter.api.Test;
import software.ulpgc.pathfinder.RouteFormatter;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RouteFormatterTest {

    private final RouteFormatter formatter = new RouteFormatter();

    @Test
    void formatsRouteWithDefaultSeparator() {
        assertEquals("A -> B -> C (weight: 7.50)", formatter.format(List.of("A", "B", "C"), 7.5));
    }

    @Test
    void formatsSingleNodeRoute() {
        assertEquals("A (weight: 0.00)", formatter.format(List.of("A"), 0));
    }

    @Test
    void formatsRouteWithCustomSeparator() {
        assertEquals("A|B (weight: 1.00)", new RouteFormatter("|").format(List.of("A", "B"), 1));
    }

    @Test
    void returnsNoRouteForNullOrEmptyPath() {
        assertEquals("No route", formatter.format(null, 3));
        assertEquals("No route", formatter.format(List.of(), 3));
    }

    @Test
    void rejectsNullOrEmptySeparator() {
        assertThrows(IllegalArgumentException.class, () -> new RouteFormatter(null));
        assertThrows(IllegalArgumentException.class, () -> new RouteFormatter(""));
    }

    @Test
    void countsHops() {
        assertEquals(2, formatter.hops(List.of("A", "B", "C")));
        assertEquals(0, formatter.hops(List.of("A")));
        assertEquals(0, formatter.hops(null));
    }

    @Test
    void summarizesRoute() {
        assertEquals("A to C: 2 hops, total 9.00, average 4.50",
                formatter.summary(List.of("A", "B", "C"), 9));
    }

    @Test
    void summaryOfEmptyRouteSaysSo() {
        assertEquals("Empty route", formatter.summary(List.of(), 0));
    }
}
