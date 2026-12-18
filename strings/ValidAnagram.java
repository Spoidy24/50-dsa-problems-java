/**
 * Valid Anagram
 *
 * Problem: Check whether two strings are anagrams of each other.
 *
 * Approach: Count letter frequencies of the first string, subtract for the second; all counts must end at zero.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1) for a fixed alphabet
 */
public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c-'a']++;
        for (char c : t.toCharArray()) if (--count[c-'a'] < 0) return false;
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isAnagram("anagram","nagaram")); // true
        System.out.println(isAnagram("rat","car"));         // false
    }
}
