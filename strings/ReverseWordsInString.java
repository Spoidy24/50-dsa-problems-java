/**
 * Reverse Words in a String
 *
 * Problem: Reverse the order of words in a string, collapsing extra spaces.
 *
 * Approach: Split on whitespace, then join the words back in reverse order.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class ReverseWordsInString {
    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        Collections.reverse(Arrays.asList(words));
        return String.join(" ", words);
    }
    public static void main(String[] args) {
        System.out.println(reverseWords("  the sky   is blue ")); // blue is sky the
    }
}
