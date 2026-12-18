/**
 * Fast Exponentiation (Power)
 *
 * Problem: Compute x raised to the power n (n may be negative) efficiently.
 *
 * Approach: Binary exponentiation: square the base and halve the exponent each step.
 *
 * Time Complexity:  O(log n)
 * Space Complexity: O(1)
 */
public class FastExponentiation {
    public static double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) { x = 1 / x; exp = -exp; }
        double result = 1.0;
        while (exp > 0) {
            if ((exp & 1) == 1) result *= x;
            x *= x;
            exp >>= 1;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(myPow(2.0, 10));  // 1024.0
        System.out.println(myPow(2.0, -2));  // 0.25
    }
}
