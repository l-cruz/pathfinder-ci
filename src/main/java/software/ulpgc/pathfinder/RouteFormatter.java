package software.ulpgc.pathfinder;

import java.util.List;
import java.util.Locale;

/**
 * Da formato legible a una ruta calculada sobre el grafo (lista de vertices + peso total).
 */
public class RouteFormatter {
    private final String separator;

    public RouteFormatter() {
        this(" -> ");
    }

    public RouteFormatter(String separator) {
        if (separator == null || separator.isEmpty()) {
            throw new IllegalArgumentException("Separator must not be empty");
        }
        this.separator = separator;
    }

    public String format(List<String> path, double weight) {
        if (path == null || path.isEmpty()) {
            return "No route";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                sb.append(separator);
            }
            sb.append(path.get(i));
        }
        sb.append(String.format(Locale.ROOT, " (weight: %.2f)", weight));
        return sb.toString();
    }

    public int hops(List<String> path) {
        if (path == null || path.size() < 2) {
            return 0;
        }
        return path.size() - 1;
    }

    public String summary(List<String> path, double weight) {
        int hops = hops(path);
        if (hops == 0) {
            return "Empty route";
        }
        String origin = path.get(0);
        String destination = path.get(path.size() - 1);
        double average = weight / hops;
        return String.format(Locale.ROOT, "%s to %s: %d hops, total %.2f, average %.2f",
                origin, destination, hops, weight, average);
    }
}
