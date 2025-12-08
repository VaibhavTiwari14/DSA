package Graph;

import java.util.ArrayList;
import java.util.List;

public class GraphImplementation {

    public static List<List<Integer>> arrayToList(int[][] graph) {
        List<List<Integer>> list = new ArrayList<>();
        int n = graph.length;

        for (int i = 0; i < n; i++) {
            List<Integer> neighbors = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if (graph[i][j] != 0) {
                    neighbors.add(j);
                }
            }
            list.add(neighbors);
        }
        return list;
    }

    public static int[][] listToArray(List<List<Integer>> graph) {
        int n = graph.size();
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int neighbor : graph.get(i)) {
                matrix[i][neighbor] = 1;
            }
        }
        return matrix;
    }
}
