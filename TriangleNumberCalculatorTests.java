/**
 * Unit tests for TriangleNumberCalculator.
 * No external libraries required — plain Java assertions.
 *
 * Compile: javac *.java
 * Run:     java TriangleNumberCalculatorTests
 */
public class TriangleNumberCalculatorTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void assertEqual(String testName, int expected, int actual) {
        if (expected == actual) {
            System.out.println("  PASS  " + testName);
            passed++;
        } else {
            System.out.println("  FAIL  " + testName
                    + " | expected: " + expected + " | got: " + actual);
            failed++;
        }
    }

    // --- value() tests ---

    private static void testValueN1() {
        assertEqual("value(1) = 1", 1, new TriangleNumberCalculator().value(1));
    }

    private static void testValueN2() {
        assertEqual("value(2) = 3", 3, new TriangleNumberCalculator().value(2));
    }

    private static void testValueN3() {
        assertEqual("value(3) = 6", 6, new TriangleNumberCalculator().value(3));
    }

    private static void testValueN4() {
        assertEqual("value(4) = 10", 10, new TriangleNumberCalculator().value(4));
    }

    private static void testValueN10() {
        assertEqual("value(10) = 55", 55, new TriangleNumberCalculator().value(10));
    }

    // --- add() tests ---

    private static void testAdd1And1() {
        assertEqual("add(1,1) = 2", 2, new TriangleNumberCalculator().add(1, 1));
    }

    private static void testAdd2And3() {
        assertEqual("add(2,3) = 9", 9, new TriangleNumberCalculator().add(2, 3));
    }

    private static void testAdd4And2() {
        assertEqual("add(4,2) = 13", 13, new TriangleNumberCalculator().add(4, 2));
    }

    private static void testAddIsCommutative() {
        TriangleNumberCalculator c = new TriangleNumberCalculator();
        assertEqual("add(3,5) == add(5,3)", c.add(3, 5), c.add(5, 3));
    }

    // --- subtract() tests ---

    private static void testSubtract1And1() {
        assertEqual("subtract(1,1) = 0", 0, new TriangleNumberCalculator().subtract(1, 1));
    }

    private static void testSubtract2And3() {
        assertEqual("subtract(2,3) = -3", -3, new TriangleNumberCalculator().subtract(2, 3));
    }

    private static void testSubtract4And2() {
        assertEqual("subtract(4,2) = 7", 7, new TriangleNumberCalculator().subtract(4, 2));
    }

    private static void testSubtractNegativeResult() {
        // T(2)=3, T(4)=10  →  3 - 10 = -7
        assertEqual("subtract(2,4) = -7", -7, new TriangleNumberCalculator().subtract(2, 4));
    }

    public static void main(String[] args) {
        System.out.println("Running TriangleNumberCalculator tests...\n");

        testValueN1();
        testValueN2();
        testValueN3();
        testValueN4();
        testValueN10();

        testAdd1And1();
        testAdd2And3();
        testAdd4And2();
        testAddIsCommutative();

        testSubtract1And1();
        testSubtract2And3();
        testSubtract4And2();
        testSubtractNegativeResult();

        System.out.println();
        System.out.println("Results: " + passed + " passed, " + failed + " failed out of " + (passed + failed) + " tests.");
        if (failed > 0) System.exit(1);
    }
}
