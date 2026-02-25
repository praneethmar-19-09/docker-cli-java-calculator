import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Advanced Java Calculator ===");

        while (true) {

            System.out.println("\nChoose operation:");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Power");
            System.out.println("6. Modulo");
            System.out.println("7. Square Root");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            if (choice == 8) {
                System.out.println("Exiting calculator...");
                break;
            }

            double a, b, result = 0;

            switch (choice) {

                case 1:
                    System.out.print("Enter first number: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    b = scanner.nextDouble();
                    result = a + b;
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    b = scanner.nextDouble();
                    result = a - b;
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    b = scanner.nextDouble();
                    result = a * b;
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    b = scanner.nextDouble();
                    if (b == 0) {
                        System.out.println("Cannot divide by zero!");
                        continue;
                    }
                    result = a / b;
                    break;

                case 5:
                    System.out.print("Enter base: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter exponent: ");
                    b = scanner.nextDouble();
                    result = Math.pow(a, b);
                    break;

                case 6:
                    System.out.print("Enter first number: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    b = scanner.nextDouble();
                    result = a % b;
                    break;

                case 7:
                    System.out.print("Enter number: ");
                    a = scanner.nextDouble();
                    result = Math.sqrt(a);
                    break;

                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            System.out.println("Result: " + result);
        }

        scanner.close();
    }
}