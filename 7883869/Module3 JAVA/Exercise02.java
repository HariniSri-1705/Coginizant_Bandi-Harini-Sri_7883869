import java.util.Scanner;

public class Exercise02_SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double first = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double second = scanner.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        double result;
        switch (operator) {
            case '+' -> result = first + second;
            case '-' -> result = first - second;
            case '*' -> result = first * second;
            case '/' -> result = second == 0 ? Double.NaN : first / second;
            default -> {
                System.out.println("Invalid operator.");
                scanner.close();
                return;
            }
        }

        System.out.printf("Result: %.2f %c %.2f = %.2f%n", first, operator, second, result);
        scanner.close();
    }
}