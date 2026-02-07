public class Calculator {
    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square an integer
    public int square(int num) {
        return num * num;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Calculate: (3 * 4 + 5 * 7)^2
        int expression1Part1 = calc.multiply(3, 4);
        int expression1Part2 = calc.multiply(5, 7);
        int result1Sum = calc.add(expression1Part1, expression1Part2);
        int result1 = calc.square(result1Sum);

        System.out.println("(3 * 4 + 5 * 7)^2 = " + result1);

        // Calculate: (4 + 7)^2 + (8 + 3)^2
        int expression2Part1 = calc.add(4, 7);
        int  expression2Part1Squared = calc.square( expression2Part1);
        int  expression2Part2 = calc.add(8, 3);
        int result2Part2Squared = calc.square( expression2Part2);
        int result2 = calc.add( expression2Part1Squared, result2Part2Squared);

        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}