/**
 * Tower of Hanoi
 *
 * Problem: Move n disks from a source peg to a target peg using an auxiliary peg, never placing a larger disk on a smaller one.
 *
 * Approach: Recursively move n-1 disks out of the way, move the largest disk, then move the n-1 disks on top.
 *
 * Time Complexity:  O(2^n)
 * Space Complexity: O(n) stack
 */
public class TowerOfHanoi {
    public static void hanoi(int n, char from, char to, char aux) {
        if (n == 0) return;
        hanoi(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        hanoi(n - 1, aux, to, from);
    }
    public static void main(String[] args) { hanoi(3, 'A', 'C', 'B'); } // 7 moves
}
