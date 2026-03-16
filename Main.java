/**
 * Driver program demonstrating TriangleNumberCalculator.
 * Matches all expected outputs from the spec.
 *
 * Compile: javac *.java
 * Run:     java Main
 */
public class Main {
    public static void main(String[] args) {
        TriangleNumberCalculator calculator = new TriangleNumberCalculator();

        System.out.println("--- value() ---");
        System.out.println(calculator.value(1));       // 1
        System.out.println(calculator.value(2));       // 3
        System.out.println(calculator.value(4));       // 10

        System.out.println("--- add() ---");
        System.out.println(calculator.add(1, 1));      // 2
        System.out.println(calculator.add(2, 3));      // 9
        System.out.println(calculator.add(4, 2));      // 13

        System.out.println("--- subtract() ---");
        System.out.println(calculator.subtract(1, 1)); // 0
        System.out.println(calculator.subtract(2, 3)); // -3
        System.out.println(calculator.subtract(4, 2)); // 7
    }
}
