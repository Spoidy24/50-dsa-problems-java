/**
 * Breadth-First Search (BFS)
 *
 * Problem: Traverse a graph level by level from a start node, visiting nearest neighbours first.
 *
 * Approach: Use a queue plus a visited set; enqueue unvisited neighbours as they are discovered.
 *
 * Time Complexity:  O(V + E)
 * Space Complexity: O(V)
 */
import java.util.*;
public class BreadthFirstSearch {
    public static List<Integer> bfs(Map<Integer,List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start); visited.add(start);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.getOrDefault(node, List.of()))
                if (visited.add(next)) queue.offer(next);
        }
        return order;
    }
    public static void main(String[] args) {
        Map<Integer,List<Integer>> g = Map.of(
            0, List.of(1,2), 1, List.of(0,3), 2, List.of(0,3), 3, List.of(1,2));
        System.out.println(bfs(g, 0)); // [0, 1, 2, 3]
    }
}
