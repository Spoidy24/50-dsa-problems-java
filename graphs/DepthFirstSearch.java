/**
 * Depth-First Search (DFS)
 *
 * Problem: Traverse a graph by exploring as deep as possible along each branch before backtracking.
 *
 * Approach: Recursion with a visited set (equivalently, an explicit stack).
 *
 * Time Complexity:  O(V + E)
 * Space Complexity: O(V)
 */
import java.util.*;
public class DepthFirstSearch {
    public static List<Integer> dfs(Map<Integer,List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        dfs(graph, start, new HashSet<>(), order);
        return order;
    }
    private static void dfs(Map<Integer,List<Integer>> g, int node,
                            Set<Integer> visited, List<Integer> order) {
        if (!visited.add(node)) return;
        order.add(node);
        for (int next : g.getOrDefault(node, List.of())) dfs(g, next, visited, order);
    }
    public static void main(String[] args) {
        Map<Integer,List<Integer>> g = Map.of(
            0, List.of(1,2), 1, List.of(0,3), 2, List.of(0,3), 3, List.of(1,2));
        System.out.println(dfs(g, 0)); // [0, 1, 3, 2]
    }
}
