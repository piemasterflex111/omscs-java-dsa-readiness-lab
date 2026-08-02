/**
 * Big-O Analysis exercise class.
 *
 * Students analyze the time and space complexity of each method
 * and then replace the UnsupportedOperationException stubs with
 * working implementations that match the stated complexity.
 *
 * TODO:
 *   - Determine the Big-O (time and space) for each method.
 *   - Replace stubs with correct implementations.
 *   - Add Javadoc comments with your complexity reasoning.
 */
public class BigOAnalysis {

    // ------------------------------------------------------------------
    // 1. Linear Search — O(n) time, O(1) space
    // ------------------------------------------------------------------

    /**
     * Returns the index of target in arr, or -1 if not found.
     * Expected: O(n) time, O(1) space.
     */
    public int linearSearch(int[] arr, int target) {
        throw new UnsupportedOperationException("Not yet implemented — implement linear search in O(n) time.");
    }

    // ------------------------------------------------------------------
    // 2. Binary Search — O(log n) time, O(1) space
    // ------------------------------------------------------------------

    /**
     * Returns the index of target in a *sorted* array, or -1 if not found.
     * Expected: O(log n) time, O(1) space.
     */
    public int binarySearch(int[] arr, int target) {
        throw new UnsupportedOperationException("Not yet implemented — implement binary search in O(log n) time.");
    }

    // ------------------------------------------------------------------
    // 3. Nested Loop — O(n²) time, O(1) space
    // ------------------------------------------------------------------

    /**
     * Returns the number of pairs (i, j) where i < j and arr[i] + arr[j] == target.
     * Expected: O(n²) time, O(1) space (naive).
     * Challenge: O(n) time using a hash set.
     */
    public int countPairs(int[] arr, int target) {
        throw new UnsupportedOperationException("Not yet implemented — implement pair counting.");
    }

    // ------------------------------------------------------------------
    // 4. String Reversal (iterative) — O(n) time, O(n) space
    // ------------------------------------------------------------------

    /**
     * Returns the reversed version of s.
     * Expected: O(n) time, O(n) space for the StringBuilder.
     */
    public String reverseString(String s) {
        throw new UnsupportedOperationException("Not yet implemented — reverse the string.");
    }

    // ------------------------------------------------------------------
    // 5. Duplicate Check — O(n) time, O(n) space (optional)
    // ------------------------------------------------------------------

    /**
     * Returns true if any value appears at least twice in the array.
     * Expected: O(n) time. Space depends on approach: O(n) with HashSet,
     *           O(1) if you can modify the array (sort first).
     */
    public boolean containsDuplicate(int[] arr) {
        throw new UnsupportedOperationException("Not yet implemented — detect duplicate values.");
    }

    // ------------------------------------------------------------------
    // 6. Max Subarray Sum (Kadane's) — O(n) time, O(1) space
    // ------------------------------------------------------------------

    /**
     * Returns the maximum sum of any contiguous subarray.
     * Expected: O(n) time, O(1) space using Kadane's algorithm.
     */
    public int maxSubarraySum(int[] arr) {
        throw new UnsupportedOperationException("Not yet implemented — implement Kadane's algorithm.");
    }

    // ------------------------------------------------------------------
    // 7. Count Frequency — O(n) time, O(k) space
    // ------------------------------------------------------------------

    /**
     * Counts occurrences of each character in s and returns a String mapping.
     * Expected: O(n) time, O(k) space where k = distinct characters (at most 26 for lowercase).
     * Example: "aabbbcc" → "a→2, b→3, c→2"
     * Use a StringBuilder to avoid O(n²) string concatenation.
     */
    public String countFrequencies(String s) {
        throw new UnsupportedOperationException("Not yet implemented — count character frequencies.");
    }

    // ------------------------------------------------------------------
    // 8. Fibonacci — O(n) time, O(1) space (iterative)
    // ------------------------------------------------------------------

    /**
     * Returns the nth Fibonacci number (0-indexed: F(0)=0, F(1)=1, F(2)=1, ...).
     * Expected: O(n) time, O(1) space.
     * Challenge: O(log n) using matrix exponentiation.
     */
    public int fibonacci(int n) {
        throw new UnsupportedOperationException("Not yet implemented — compute Fibonacci iteratively.");
    }

    // ------------------------------------------------------------------
    // 9. Two Sum — O(n) time, O(n) space
    // ------------------------------------------------------------------

    /**
     * Returns the indices of two numbers that add up to target.
     * Expected: O(n) time and space using a HashMap.
     * Exactly one solution exists. Return null if no solution.
     */
    public int[] twoSum(int[] nums, int target) {
        throw new UnsupportedOperationException("Not yet implemented — find two sum indices.");
    }

    // ------------------------------------------------------------------
    // 10. Factorial — O(n) time, O(n) space (call stack) or O(1) iterative
    // ------------------------------------------------------------------

    /**
     * Returns n!  (n factorial).  Throws IllegalArgumentException for n < 0.
     * Expected: O(n) time.  Space depends on approach:
     *   - Recursive: O(n) call-stack depth.
     *   - Iterative: O(1) auxiliary space.
     */
    public long factorial(int n) {
        throw new UnsupportedOperationException("Not yet implemented — compute factorial.");
    }

    // ------------------------------------------------------------------
    // 11. Is Palindrome — O(n) time, O(1) space
    // ------------------------------------------------------------------

    /**
     * Returns true if s reads the same forward and backward.
     * Expected: O(n) time, O(1) space using two-pointer approach.
     */
    public boolean isPalindrome(String s) {
        throw new UnsupportedOperationException("Not yet implemented — check palindrome with two pointers.");
    }

    // ------------------------------------------------------------------
    // 12. Merge Two Sorted Arrays — O(n+m) time, O(1) space (in-place)
    // ------------------------------------------------------------------

    /**
     * Merges sorted arrays arr1 and arr2 into a single sorted result.
     * Expected: O(n + m) time, O(n + m) space for the result array.
     */
    public int[] mergeSorted(int[] arr1, int[] arr2) {
        throw new UnsupportedOperationException("Not yet implemented — merge two sorted arrays.");
    }

    // ------------------------------------------------------------------
    // 13. Rotate Array — O(n) time, O(1) space (in-place)
    // ------------------------------------------------------------------

    /**
     * Rotates arr to the right by k steps in-place using the reversal algorithm.
     * Expected: O(n) time, O(1) space.
     * GCD k and n is not required — k may be larger than n, so use k % n.
     */
    public void rotateArray(int[] arr, int k) {
        throw new UnsupportedOperationException("Not yet implemented — rotate array in-place.");
    }

    // ------------------------------------------------------------------
    // 14. Anagram Check — O(n) time, O(k) space
    // ------------------------------------------------------------------

    /**
     * Returns true if s1 and s2 are anagrams (same characters, same counts).
     * Expected: O(n) time, O(k) space where k = character set size (at most 26 for lowercase).
     */
    public boolean isAnagram(String s1, String s2) {
        throw new UnsupportedOperationException("Not yet implemented — check anagrams.");
    }
}