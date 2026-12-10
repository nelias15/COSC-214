import java.util.*;

public class Lab8 {

    public static Map<String, List<String>> buildGraphUVWXYZ() {
        Map<String, List<String>> graph = new HashMap<>();
        for (String node : new String[]{"U", "V", "W", "X", "Y", "Z"}) {
            graph.put(node, new ArrayList<>());
        }
        graph.get("U").add("V"); graph.get("V").add("U");
        graph.get("V").add("Z"); graph.get("Z").add("V");
        graph.get("V").add("V"); // self-loop
        graph.get("W").add("Z"); graph.get("Z").add("W");
        graph.get("X").add("Z"); graph.get("Z").add("X");
        graph.get("W").add("X"); graph.get("X").add("W");
        graph.get("U").add("W"); graph.get("W").add("U");
        graph.get("W").add("Y"); graph.get("Y").add("W");
        graph.get("U").add("Y"); graph.get("Y").add("U");
        return graph;
    }

    public static void printAdjList(Map<String, List<String>> graph) {
        for (String node : new TreeMap<>(graph).keySet()) {
            System.out.println(node + " -> " + graph.get(node));
        }
    }

    public static int[][] buildMatrix() {
        int n = 6;
        int[][] matrix = new int[n][n];
        matrix[0][1] = 1; matrix[1][0] = 1;
        matrix[1][5] = 1; matrix[5][1] = 1;
        matrix[1][1] = 1; // self-loop
        matrix[2][5] = 1; matrix[5][2] = 1;
        matrix[3][5] = 1; matrix[5][3] = 1;
        matrix[2][3] = 1; matrix[3][2] = 1;
        matrix[0][2] = 1; matrix[2][0] = 1;
        matrix[2][4] = 1; matrix[4][2] = 1;
        matrix[0][4] = 1; matrix[4][0] = 1;
        return matrix;
    }

    public static void printMatrix(int[][] matrix) {
        String[] labels = {"U", "V", "W", "X", "Y", "Z"};
        System.out.print("  ");
        for (String l : labels) System.out.print(l + " ");
        System.out.println();
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(labels[i] + " ");
            for (int val : matrix[i]) System.out.print(val + " ");
            System.out.println();
        }
    }

    public static Map<Integer, List<Integer>> buildGraph(int[][] edges) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            graph.putIfAbsent(u, new ArrayList<>());
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        return graph;
    }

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

    public static int[][] buildMatrix(int[][] edges, int n) {
        int[][] matrix = new int[n][n];
        for (int[] e : edges) {
            matrix[e[0]][e[1]] = 1;
            matrix[e[1]][e[0]] = 1;
        }
        return matrix;
    }

    public static int degree(int[][] matrix, int node) {
        int count = 0;
        for (int j = 0; j < matrix.length; j++) {
            count += matrix[node][j];
        }
        return count;
    }

    public static Map<Integer, List<Integer>> matrixToList(int[][] matrix) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < matrix.length; i++) {
            graph.put(i, new ArrayList<>());
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] == 1) {
                    graph.get(i).add(j);
                }
            }
        }
        return graph;
    }

    public static void main(String[] args) {
        printAdjList(buildGraphUVWXYZ());
        System.out.println();
        printMatrix(buildMatrix());
        System.out.println();

        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {4, 5}};
        Map<Integer, List<Integer>> graph = buildGraph(edges);
        System.out.print("BFS from 0: ");
        bfs(graph, 0);

        int[][] quizEdges = {{0, 1}, {0, 2}, {1, 2}, {2, 3}};
        int[][] quizMatrix = buildMatrix(quizEdges, 4);
        System.out.println("Degree of 2: " + degree(quizMatrix, 2));
        System.out.println("Matrix to list: " + matrixToList(quizMatrix));
    }
}
