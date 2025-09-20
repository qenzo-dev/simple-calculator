import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        double num1, num2, result;

        // Keep running while the choice is not 5 (Exit)
        while (choice != 5) {
            // Display menu
            System.out.println("\n===== Simple Calculator =====");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (choice >= 1 && choice <= 4) {
                // Input two numbers
                System.out.print("Enter first number: ");
                num1 = input.nextDouble();
                System.out.print("Enter second number: ");
                num2 = input.nextDouble();

                switch (choice) {
                    case 1:
                        result = num1 + num2;
                        System.out.println("Result = " + result);
                        break;
                    case 2:
                        result = num1 - num2;
                        System.out.println("Result = " + result);
                        break;
                    case 3:
                        result = num1 * num2;
                        System.out.println("Result = " + result);
                        break;
                    case 4:
                        if (num2 != 0) {
                            result = num1 / num2;
                            System.out.println("Result = " + result);
                        } else {
                            System.out.println("Error! Division by zero.");
                        }
                        break;
                }
            } else if (choice != 5) {
                System.out.println("Invalid choice! Please try again.");
            }
        }

        System.out.println("Exiting... Goodbye!");
        input.close();  // close input
    }
}