/**
 * Performs calculations with triangular numbers.
 *
 * A triangular number is the sum of all positive integers up to n.
 * Formula: T(n) = n * (n + 1) / 2
 *
 * Examples:
 *   T(1) = 1
 *   T(2) = 1 + 2 = 3
 *   T(3) = 1 + 2 + 3 = 6
 *   T(4) = 1 + 2 + 3 + 4 = 10
 */
public class TriangleNumberCalculator {

    /**
     * Returns the nth triangular number.
     * @param n a positive integer
     * @return the nth triangular number
     */
    public int value(int n) {
        return n * (n + 1) / 2;
    }

    /**
     * Adds the nth and mth triangular numbers.
     * @return T(n) + T(m)
     */
    public int add(int n, int m) {
        return value(n) + value(m);
    }

    /**
     * Subtracts the mth triangular number from the nth.
     * @return T(n) - T(m)
     */
    public int subtract(int n, int m) {
        return value(n) - value(m);
    }
}
