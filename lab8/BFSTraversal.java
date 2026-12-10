import java.util.*;

public class BFSTraversal {

    public static void bfs(Map<Integer, List<Integer>> graph, int start) {
        if (!graph.containsKey(start)) return;
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        visited.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            for (int neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.putIfAbsent(0, new ArrayList<>());
        graph.putIfAbsent(1, new ArrayList<>());
        graph.putIfAbsent(2, new ArrayList<>());
        graph.putIfAbsent(3, new ArrayList<>());
        graph.putIfAbsent(4, new ArrayList<>());
        graph.putIfAbsent(5, new ArrayList<>());

        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {4, 5}};
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        bfs(graph, 0);
    }
}
