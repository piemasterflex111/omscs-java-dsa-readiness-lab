// TODO Student: Implement this exercise class (Day 7 - Recursion)
// This exercise introduces recursion — a technique where a function calls
// itself to solve smaller instances of the same problem. Every recursive
// function needs two parts:
//   1. BASE CASE: The condition that stops recursion (prevents infinite loops).
//   2. RECURSIVE CASE: The call to itself with a smaller/simpler input.
// Recursion mirrors mathematical induction and is essential for tree/graph
// traversal, divide-and-conquer algorithms, and backtracking.
// WARNING: Missing base cases cause StackOverflowError.

/**
 * RecursionLesson — a collection of classic recursive algorithms.
 * Covers linear recursion, tail recursion, and binary recursion.
 *
 * Each method is a stub. The student must implement the body.
 *
 * Time complexity targets (for reference):
 *   - factorial:        O(n)       linear, depth n
 *   - fibonacci:        O(2^n) naive, O(n) if memoized (extension)
 *   - sum:              O(n)       linear, depth n
 *   - binarySearch:     O(log n)   logarithmic, depth log n
 *   - reverse:          O(n)       linear, depth n
 *   - power:            O(n)       linear, O(log n) if optimized (extension)
 *   - countDown:        O(n)       linear, depth n (side-effect recursion)
 */
public class RecursionLesson {

    /**
     * factorial — compute n! (n factorial).
     *   Mathematical definition:
     *     0! = 1
     *     n! = n * (n-1)!
     *
     * Note: This method should throw IllegalArgumentException for n < 0.
     *
     * @param n a non-negative integer
     * @return n! (the product of all positive integers up to n)
     */
    public static long factorial(int n) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * fibonacci — compute the nth Fibonacci number using naive recursion.
     *   Mathematical definition:
     *     F(0) = 0
     *     F(1) = 1
     *     F(n) = F(n-1) + F(n-2)  for n >= 2
     *
     * Note: This is intentionally O(2^n) — the student may optimize
     * with memoization as an extension exercise.
     *
     * @param n the index in the Fibonacci sequence
     * @return the nth Fibonacci number
     */
    public static int fibonacci(int n) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * sum — compute the sum of elements in an array recursively.
     *
     *   Base case:   if index == array.length, return 0.
     *   Recursive:   return array[index] + sum(array, index + 1).
     *
     * @param arr   the array of integers
     * @param index the current index being processed (starts at 0)
     * @return the sum of all elements from index to end
     */
    public static int sum(int[] arr, int index) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * Binary search on a sorted array using recursion.
     *
     *   Base cases:
     *     - lo > hi: key not found, return -1.
     *     - arr[mid] == key: return mid.
     *   Recursive cases:
     *     - key < arr[mid]: search left half (lo to mid-1).
     *     - key > arr[mid]: search right half (mid+1 to hi).
     *
     * This method is O(log n) with log n recursion depth.
     *
     * @param arr the sorted array of integers
     * @param key the value to find
     * @return the index of key, or -1 if not found
     */
    public static int binarySearch(int[] arr, int key) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * reverse — reverse a string using recursion.
     *
     *   Base case:   if str.length <= 1, return str.
     *   Recursive:   return lastChar + reverse(rest).
     *
     * @param str the string to reverse
     * @return the reversed string
     */
    public static String reverse(String str) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * power — compute base^exponent using recursion.
     *
     *   Base case:   if exponent == 0, return 1.
     *   Recursive:   return base * power(base, exponent - 1).
     *
     * Extension: implement a faster version in O(log n) using
     *   if exponent is even: power(base*base, exponent/2)
     *   if exponent is odd:  base * power(base, exponent-1)
     *
     * @param base     the base number
     * @param exponent the non-negative exponent
     * @return base raised to the power of exponent
     */
    public static double power(double base, int exponent) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * countDown — print numbers from n down to 1 (side effect).
     *
     *   Base case:   if n <= 0, do nothing (return).
     *   Recursive:   print n, then countDown(n - 1).
     *
     * This demonstrates recursion with side effects (not return values).
     *
     * @param n the starting count (print n, n-1, ..., 1)
     */
    public static void countDown(int n) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * countDownHelper — internal helper for countDown shown below
     * for direct recursion demonstration.
     *
     * @param n the starting count
     */
    public static void countDownHelper(int n) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * stringPermutations — generate all permutations of a string.
     *
     *   This uses a classic recursive backtracking approach:
     *     Base case: if string is empty, return a list with one empty string.
     *     Recursive: For each character, remove it and prepend it to every
     *     permutation of the remaining string.
     *
     * Console output example for "abc":
     *   abc
     *   acb
     *   bac
     *   bca
     *   cab
     *   cba
     *
     * This demonstrates multiple recursive calls (branching recursion).
     *
     * This stub is intentionally more open-ended. The student must:
     *   1. Create a java.util.ArrayList<String> for accumulated permutations.
     *   2. Implement the recursive helper that builds permutations.
     *   3. Un-comment and fix the implementation by applying your understanding
     *      of base cases, recursive cases, and string manipulation.
     *
     * Hint: think of this as a tree — depth = string length, branching factor
     *       = remaining characters.
     *
     * @param s the string to permute (prints all permutations to stdout)
     */
    public static void stringPermutations(String s) {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    /**
     * toString — return a description of this lesson.
     * (This method is already complete. You do not need to change it.)
     */
    @Override
    public String toString() {
        return "RecursionLesson: "
                + "factorial, fibonacci, sum, binarySearch, reverse, "
                + "power, countDown, stringPermutations";
    }
}