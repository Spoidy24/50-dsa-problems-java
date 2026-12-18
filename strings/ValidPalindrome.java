/**
 * Valid Palindrome
 *
 * Problem: Check whether a string is a palindrome, ignoring case and non-alphanumeric characters.
 *
 * Approach: Two pointers from both ends, skipping characters that are not letters or digits.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++; r--;
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
    }
}
