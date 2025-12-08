package Graph;

import java.util.*;

public class Traversal {

    public static void dfs(int[][] graph, boolean[] visited, List<Integer> result, int node) {
        visited[node] = true;
        result.add(node);

        for (int i = 0; i < graph[node].length; i++) {
            if (graph[node][i] == 1 && !visited[i]) {
                dfs(graph, visited, result, i);
            }
        }
    }

    public static void dfs(List<List<Integer>> graph, boolean[] visited, List<Integer> result, int node) {
        visited[node] = true;
        result.add(node);

        for (int neighbour : graph.get(node)) {
            if (!visited[neighbour]) {
                dfs(graph, visited, result, neighbour);
            }
        }
    }

    public static List<Integer> bfs(int[][] graph) {
        List<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[graph.length];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(0);
        visited[0] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int i = 0; i < graph[node].length; i++) {
                if (graph[node][i] == 1 && !visited[i]) {
                    queue.offer(i);
                    visited[i] = true;
                }
            }
        }
        return result;
    }

    /* ================= Pretty Print ================= */
    public static void print(String title, List<Integer> data) {
        System.out.println("\n" + title + ":");
        for (int node : data) {
            System.out.print(node + " -> ");
        }
        System.out.println("END");
    }

    /* ================= MAIN ================= */
    public static void main(String[] args) {
        int[][] graph = {
                {0, 1, 1, 0, 0},
                {0, 0, 1, 1, 0},
                {0, 0, 0, 0, 1},
                {0, 0, 0, 0, 1},
                {0, 0, 0, 0, 0}
        };

        boolean[] visited = new boolean[graph.length];
        List<Integer> dfsResult = new ArrayList<>();

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                dfs(graph, visited, dfsResult, i);
            }
        }

        List<Integer> bfsResult = bfs(graph);

        print("DFS Traversal", dfsResult);
        print("BFS Traversal", bfsResult);
    }
}
