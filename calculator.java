import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int num1, num2;
        double Result;
        int choice;
        char operator;

        do {
            System.out.println("Enter your choice:");
            System.out.println("1. Addition(+)");
            System.out.println("2. Subtraction(-)");
            System.out.println("3. Multiplication(*)");
            System.out.println("4. Division(/)");
            System.out.println("5. Square(^2)");
            System.out.println("6. Square root");
            System.out.println("7. Power");
            System.out.println("8. Exit");

            choice = s.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter first number:");
                    num1 = s.nextInt();
                    System.out.println("Enter second number:");
                    num2 = s.nextInt();
                    Result = num1 + num2;
                    System.out.println("Result is: " + Result);
                    break;

                case 2:
                    System.out.println("Enter first number:");
                    num1 = s.nextInt();
                    System.out.println("Enter second number:");
                    num2 = s.nextInt();
                    Result = num1 - num2;
                    System.out.println("Result is: " + Result);
                    break;

                case 3:
                    System.out.println("Enter first number:");
                    num1 = s.nextInt();
                    System.out.println("Enter second number:");
                    num2 = s.nextInt();
                    Result = num1 * num2;
                    System.out.println("Result is: " + Result);
                    break;

                case 4:
                    System.out.println("Enter first number:");
                    num1 = s.nextInt();
                    System.out.println("Enter second number:");
                    num2 = s.nextInt();
                    if (num2 != 0) {
                        Result = (double) num1 / num2;
                        System.out.println("Result is: " + Result);
                    } else {
                        System.out.println("Error! Cannot divide by zero.");
                    }
                    break;

                case 5:
                    System.out.println("Enter a number:");
                    num1 = s.nextInt();
                    Result = Math.pow(num1, 2);
                    System.out.println("Result is: " + Result);
                    break;

                case 6:
                    System.out.println("Enter a number:");
                    num1 = s.nextInt();
                    Result = Math.sqrt(num1);
                    System.out.println("Result is: " + Result);
                    break;

                case 7:
                    System.out.println("Enter base:");
                    num1 = s.nextInt();
                    System.out.println("Enter exponent:");
                    num2 = s.nextInt();
                    Result = Math.pow(num1, num2);
                    System.out.println("Result is: " + Result);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    s.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

            System.out.println("Do you want to continue? (Y/N)");
            operator = s.next().charAt(0);

        } while (operator == 'Y' || operator == 'y');

        s.close();
    }
}
