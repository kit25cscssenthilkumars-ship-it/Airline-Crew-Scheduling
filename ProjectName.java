import java.util.*;

public class ProjectName {

    // Flight class inside main class (avoids separate class issues)
    static class Flight {
        String id;
        int start;
        int end;

        Flight(String id, int start, int end) {
            this.id = id;
            this.start = start;
            this.end = end;
        }
    }

    // Check overlap
    public static boolean isConflict(Flight f1, Flight f2) {
        return !(f1.end <= f2.start || f2.end <= f1.start);
    }

    // Build graph
    public static Map<String, List<String>> buildGraph(List<Flight> flights) {
        Map<String, List<String>> graph = new LinkedHashMap<>();

        for (Flight f : flights) {
            graph.put(f.id, new ArrayList<>());
        }

        for (int i = 0; i < flights.size(); i++) {
            for (int j = i + 1; j < flights.size(); j++) {
                if (isConflict(flights.get(i), flights.get(j))) {
                    String f1 = flights.get(i).id;
                    String f2 = flights.get(j).id;

                    graph.get(f1).add(f2);
                    graph.get(f2).add(f1);
                }
            }
        }

        return graph;
    }

    // Coloring
    public static Map<String, Integer> greedyColoring(Map<String, List<String>> graph) {
        Map<String, Integer> result = new LinkedHashMap<>();

        for (String node : graph.keySet()) {
            Set<Integer> used = new HashSet<>();

            for (String neighbor : graph.get(node)) {
                if (result.containsKey(neighbor)) {
                    used.add(result.get(neighbor));
                }
            }

            int color = 1;
            while (used.contains(color)) {
                color++;
            }

            result.put(node, color);
        }

        return result;
    }

    public static void main(String[] args) {

        List<Flight> flights = new ArrayList<>();

        flights.add(new Flight("F1", 800, 1000));
        flights.add(new Flight("F2", 900, 1100));
        flights.add(new Flight("F3", 1030, 1200));
        flights.add(new Flight("F4", 1100, 1300));

        Map<String, List<String>> graph = buildGraph(flights);

        System.out.println("Conflict Graph:");
        for (String key : graph.keySet()) {
            System.out.println(key + " -> " + graph.get(key));
        }

        Map<String, Integer> coloring = greedyColoring(graph);

        System.out.println("\nCrew Assignments:");
        for (String flight : coloring.keySet()) {
            System.out.println(flight + " -> Crew " + coloring.get(flight));
        }
    }
}