/**
 * Course Schedule (Cycle Detection / Topological Sort)
 *
 * Problem: Given prerequisite pairs, decide whether all courses can be finished.
 *
 * Approach: Kahn's algorithm: repeatedly remove courses with no unmet prerequisites; if all are removed, there is no cycle.
 *
 * Time Complexity:  O(V + E)
 * Space Complexity: O(V + E)
 */
import java.util.*;
public class CourseSchedule {
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) { graph.get(p[1]).add(p[0]); indegree[p[0]]++; }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) if (indegree[i] == 0) queue.offer(i);
        int done = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll(); done++;
            for (int next : graph.get(course))
                if (--indegree[next] == 0) queue.offer(next);
        }
        return done == numCourses;
    }
    public static void main(String[] args) {
        System.out.println(canFinish(2, new int[][]{{1,0}}));        // true
        System.out.println(canFinish(2, new int[][]{{1,0},{0,1}}));  // false
    }
}
