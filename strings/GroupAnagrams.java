/**
 * Group Anagrams
 *
 * Problem: Group a list of words so that anagrams end up in the same group.
 *
 * Approach: Use the sorted letters of each word as a hash-map key.
 *
 * Time Complexity:  O(n * k log k)
 * Space Complexity: O(n * k)
 */
import java.util.*;
public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> groups = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray(); Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }
    public static void main(String[] args) {
        System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
    }
}
