package CA2;
import java.util.*;


public class InterBFSWithEnd {
    public static List<String> shortestPath(
            Map<String, List<String>> graph,
            String start,
            String target) {

        // FIFO queue: nodes discovered first are processed first.
        // This allows BFS to search level by level.
        Queue<String> queue = new ArrayDeque<>();

        // Tracks nodes that have already been discovered.
        // This prevents revisiting nodes and entering cycles.
        Set<String> visited = new HashSet<>();

        // Stores the node from which each node was discovered.
        // This is used later to reconstruct the shortest path.
        Map<String, String> parent = new HashMap<>();

        // Begin at the start node.
        queue.add(start);
        visited.add(start);
        parent.put(start, null); // The start node has no parent.

        while (!queue.isEmpty()) {
            // Remove the oldest node in the queue.
            String current = queue.remove();

            // Exit condition: the target has been reached.
            if (current.equals(target)) {
                return buildPath(parent, start, target);
            }

            // Examine each outgoing directed edge from the current node.
            for (String neighbor : graph.getOrDefault(current, List.of())) {
                // Ignore nodes that BFS has already discovered.
                if (!visited.contains(neighbor)) {

                    // Mark it visited so it cannot be added again.
                    visited.add(neighbor);

                    // Remember this node's predecessor.
                    parent.put(neighbor, current);

                    // Add the neighbor to the back of the queue.
                    // It will be processed after the current level.
                    queue.add(neighbor);
                }
            }
        }

        // The target is unreachable from the start node.
        return List.of();
    }

    private static List<String> buildPath(
            Map<String, String> parent,
            String start,
            String target) {

        LinkedList<String> path = new LinkedList<>();

        String current = target;

        // Start at the target and follow parent links backward.
        while (current != null) {
            path.addFirst(current); // Insert each node at the front.
            current = parent.get(current);
        }

        return path;
    }

    public static void main(String[] args) {
        // Directed, unweighted graph.
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", List.of("B", "C"));
        graph.put("B", List.of("D", "E"));
        graph.put("C", List.of("F"));
        graph.put("D", List.of("G"));
        graph.put("E", List.of("C", "F"));
        graph.put("F", List.of("G"));
        graph.put("G", List.of("H"));
        graph.put("H", List.of("E"));

        List<String> path = shortestPath(graph, "A", "E");

        if (path.isEmpty()) {
            System.out.println("E was not reachable");
        } else {
            System.out.println("Shortest path: " + path);

            // A path containing N nodes has N - 1 edges.
            System.out.println("Steps: " + (path.size() - 1));
        }
    }
}
