/**
 * Sieve of Eratosthenes (Count Primes)
 *
 * Problem: Count the prime numbers strictly less than n.
 *
 * Approach: Mark multiples of each prime starting from its square; unmarked numbers are prime.
 *
 * Time Complexity:  O(n log log n)
 * Space Complexity: O(n)
 */
public class SieveOfEratosthenes {
    public static int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] isComposite = new boolean[n];
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) {
                count++;
                if ((long) i * i < n)
                    for (int j = i * i; j < n; j += i) isComposite[j] = true;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countPrimes(10));  // 4 (2,3,5,7)
        System.out.println(countPrimes(100)); // 25
    }
}
