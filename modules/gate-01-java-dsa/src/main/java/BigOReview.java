/**
 * Big-O Review exercise class.
 *
 * Students review their understanding of asymptotic analysis
 * by implementing and analyzing helper methods used in Big-O
 * complexity evaluation.
 *
 * TODO:
 *   - Replace each UnsupportedOperationException with a working implementation.
 *   - Annotate each method with @BigO for time and space.
 *   - Write JUnit-style assertions in a separate test class.
 */
public class BigOReview {

    // ------------------------------------------------------------------
    // 1. Power — Exponentiation
    // ------------------------------------------------------------------

    /**
     * Computes base^exp for non-negative int exp.
     * Expected: O(log exp) time using binary exponentiation (O(exp) for naive).
     * Throws ArithmeticException for negative exponents.
     * Use long to avoid overflow for large results.
     */
    public long power(int base, int exp) {
        throw new UnsupportedOperationException("Not yet implemented — implement binary exponentiation.");
    }

    // ------------------------------------------------------------------
    // 2. Sqrt — Integer square root
    // ------------------------------------------------------------------

    /**
     * Returns floor(sqrt(n)) for a non-negative integer n.
     * Expected: O(log n) time using binary search on the answer space.
     * Throws IllegalArgumentException for negative input.
     */
    public int sqrt(int n) {
        throw new UnsupportedOperationException("Not yet implemented — compute integer square root.");
    }

    // ------------------------------------------------------------------
    // 3. Is Prime — Primality test
    // ------------------------------------------------------------------

    /**
     * Returns true if n is a prime number.
     * Expected: O(sqrt(n)) time — only check divisors up to sqrt(n).
     * Throws IllegalArgumentException for n < 0.
     */
    public boolean isPrime(int n) {
        throw new UnsupportedOperationException("Not yet implemented — check primality in O(sqrt(n)).");
    }

    // ------------------------------------------------------------------
    // 4. Sieve of Eratosthenes — Count primes up to n
    // ------------------------------------------------------------------

    /**
     * Returns the number of primes in [2, n] using the Sieve of Eratosthenes.
     * Expected: O(n log log n) time, O(n) space.
     */
    public int countPrimes(int n) {
        throw new UnsupportedOperationException("Not yet implemented — implement Sieve of Eratosthenes.");
    }

    // ------------------------------------------------------------------
    // 5. GCD — Greatest Common Divisor
    // ------------------------------------------------------------------

    /**
     * Returns the greatest common divisor of a and b.
     * Expected: O(log(min(a, b))) time using Euclidean algorithm.
     * Handles negative inputs by taking absolute values.
     */
    public int gcd(int a, int b) {
        throw new UnsupportedOperationException("Not yet implemented — compute GCD with Euclidean algorithm.");
    }

    // ------------------------------------------------------------------
    // 6. LCM — Least Common Multiple
    // ------------------------------------------------------------------

    /**
     * Returns the least common multiple of a and b.
     * Expected: O(log(min(a, b))) time — reuse gcd.
     */
    public int lcm(int a, int b) {
        throw new UnsupportedOperationException("Not yet implemented — compute LCM.");
    }

    // ------------------------------------------------------------------
    // 7. Bit count — Set bits
    // ------------------------------------------------------------------

    /**
     * Returns the number of 1-bits in the binary representation of n.
     * Expected: O(k) time where k = number of set bits (Brian Kernighan's algorithm)
     *           or O(log n) for bit-by-bit scan.
     * n may be negative (two's complement).
     */
    public int countSetBits(int n) {
        throw new UnsupportedOperationException("Not yet implemented — count set bits.");
    }

    // ------------------------------------------------------------------
    // 8. Power Set — All subsets
    // ------------------------------------------------------------------

    /**
     * Returns the total number of subsets of a list of size n.
     * Expected: O(2^n) subsets, O(n * 2^n) to generate all.
     * This method just returns 2^n as a mathematical answer.
     * Throws IllegalArgumentException for n < 0.
     */
    public int powerSetSize(int n) {
        throw new UnsupportedOperationException("Not yet implemented — compute 2^n.");
    }

    // ------------------------------------------------------------------
    // 9. Merge Sort — Compare count
    // ------------------------------------------------------------------

    /**
     * Counts how many comparisons merge sort would make on an array of size n.
     * Expected: O(n log n) in the average case.
     * This estimates comparison count: n * ceil(log2(n)).
     */
    public int mergeSortComparisons(int n) {
        throw new UnsupportedOperationException("Not yet implemented — estimate merge sort comparisons.");
    }

    // ------------------------------------------------------------------
    // 10. Quick Sort — Worst case comparisons
    // ------------------------------------------------------------------

    /**
     * Returns the worst-case number of comparisons for quicksort on n elements.
     * Expected: O(n²) in the worst case.
     * Compare with merge sort's O(n log n) — explain why quicksort can be slower.
     */
    public int quickSortWorstComparisons(int n) {
        throw new UnsupportedOperationException("Not yet implemented — estimate worst-case quicksort comparisons.");
    }

    // ------------------------------------------------------------------
    // 11. Amortized Analysis — Stack with max
    // ------------------------------------------------------------------

    /**
     * Placeholder for a two-stack minimum-tracking implementation.
     * Expected amortized: O(1) time for push, pop, and getMin.
     * Students must analyze why amortized is O(1) despite occasional O(n) pop.
     */
    public int getAmortizedPushCost() {
        throw new UnsupportedOperationException("Not yet implemented — analyze amortized push cost.");
    }

    // ------------------------------------------------------------------
    // 12. Logarithm — Base change
    // ------------------------------------------------------------------

    /**
     * Returns floor(log_base(n)).
     * Expected: O(log n) time using repeated division.
     * Throws IllegalArgumentException for n <= 0 or base <= 1.
     */
    public int logarithm(int n, int base) {
        throw new UnsupportedOperationException("Not yet implemented — compute logarithm.");
    }

    // ------------------------------------------------------------------
    // 13. Counting Sort Range — O(n + k)
    // ------------------------------------------------------------------

    /**
     * Returns the number of elements in the longest consecutive sequence.
     * Expected: O(n) time using a HashSet. O(n log n) with sorting.
     */
    public int longestConsecutive(int[] nums) {
        throw new UnsupportedOperationException("Not yet implemented — find longest consecutive sequence.");
    }

    // ------------------------------------------------------------------
    // 14. Reverse Integer — O(d) where d = number of digits
    // ------------------------------------------------------------------

    /**
     * Reverses the digits of a 32-bit signed integer.
     * Throws OverflowException (custom or use int) if the reversed value overflows.
     * Expected: O(d) time where d ≈ 10 for int range. O(1) space.
     */
    public int reverseInteger(int n) {
        throw new UnsupportedOperationException("Not yet implemented — reverse integer digits.");
    }
}