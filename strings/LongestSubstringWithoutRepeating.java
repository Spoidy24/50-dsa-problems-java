/**
 * Longest Substring Without Repeating Characters
 *
 * Problem: Find the length of the longest substring with all distinct characters.
 *
 * Approach: Sliding window with a map of last-seen index; jump the left edge past any repeat.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(min(n, alphabet))
 */
import java.util.*;
public class LongestSubstringWithoutRepeating {
    public static int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> last = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (last.containsKey(c)) left = Math.max(left, last.get(c) + 1);
            last.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
    }
}
