/**
 * Daily Temperatures
 *
 * Problem: For each day, find how many days you must wait for a warmer temperature (0 if none).
 *
 * Approach: Monotonic decreasing stack of indices; a warmer day resolves all colder days on top.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class DailyTemperatures {
    public static int[] dailyTemperatures(int[] temps) {
        int[] answer = new int[temps.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temps.length; i++) {
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int prev = stack.pop();
                answer[prev] = i - prev;
            }
            stack.push(i);
        }
        return answer;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(
            dailyTemperatures(new int[]{73,74,75,71,69,72,76,73})));
        // [1, 1, 4, 2, 1, 1, 0, 0]
    }
}
