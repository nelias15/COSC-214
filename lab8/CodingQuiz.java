import java.util.*;

public class CodingQuiz {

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
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {2, 3}};
        int[][] matrix = buildMatrix(edges, 4);
        System.out.println("Degree of 2: " + degree(matrix, 2));
        System.out.println("Adjacency list: " + matrixToList(matrix));
    }
}
