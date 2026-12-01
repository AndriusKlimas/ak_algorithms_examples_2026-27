package CA2;

import java.util.*;

public class basicBFSWithEnd {
    public static boolean search(
            Map<String, List<String>> graph,
            String start,
            String target) {

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            // Exit condition: target found
            if (current.equals(target)) {
                return true;
            }

            for (String neighbor : graph.getOrDefault(current, List.of())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        // Exit condition: no path exists
        return false;
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", List.of("B", "C"));
        graph.put("B", List.of("D", "E"));
        graph.put("C", List.of("F"));
        graph.put("D", List.of("G"));
        graph.put("E", List.of("C", "F"));
        graph.put("F", List.of("G"));
        graph.put("G", List.of("H"));
        graph.put("H", List.of("E"));

        String target = "F";

        if (search(graph, "A", target)) {
            System.out.println("Found " + target);
        } else {
            System.out.println(target + " was not found");
        }
    }
}
