package CA2;
import java.util.*;

public class basicBFSNoEnd {
    public static void bfs(Map<Integer, List<Integer>> graph, int start) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : graph.getOrDefault(current, List.of())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        Map<Integer, List<Integer>> graph = new HashMap<>();

        graph.put(1, List.of(2, 3));
        graph.put(2, List.of(4, 5));
        graph.put(3, List.of(6));
        graph.put(4, List.of());
        graph.put(5, List.of());
        graph.put(6, List.of());

        bfs(graph, 1);
    }
}
