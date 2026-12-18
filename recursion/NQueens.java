/**
 * N-Queens
 *
 * Problem: Count the ways to place n queens on an n x n board so none attack each other.
 *
 * Approach: Place queens row by row, tracking attacked columns and both diagonals with sets.
 *
 * Time Complexity:  O(n!)
 * Space Complexity: O(n)
 */
import java.util.*;
public class NQueens {
    private static int count;
    public static int totalNQueens(int n) {
        count = 0;
        place(0, n, new HashSet<>(), new HashSet<>(), new HashSet<>());
        return count;
    }
    private static void place(int row, int n, Set<Integer> cols, Set<Integer> diag1, Set<Integer> diag2) {
        if (row == n) { count++; return; }
        for (int col = 0; col < n; col++) {
            if (cols.contains(col) || diag1.contains(row - col) || diag2.contains(row + col)) continue;
            cols.add(col); diag1.add(row - col); diag2.add(row + col);
            place(row + 1, n, cols, diag1, diag2);
            cols.remove(col); diag1.remove(row - col); diag2.remove(row + col);
        }
    }
    public static void main(String[] args) {
        System.out.println(totalNQueens(4)); // 2
        System.out.println(totalNQueens(8)); // 92
    }
}
