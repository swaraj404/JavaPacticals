package Practical_2;

import java.util.*;

public class calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Factorial");
            System.out.println("6. Exit");
            System.out.print("Enter Your Choice: ");
            ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.println("Enter Two Numbers:");
                    int no1 = sc.nextInt();
                    int no2 = sc.nextInt();
                    System.out.println("Addition: " + (no1 + no2));
                    break;

                case 2:
                    System.out.println("Enter Two Numbers:");
                    no1 = sc.nextInt();
                    no2 = sc.nextInt();
                    System.out.println("Subtraction: " + (no1 - no2));
                    break;

                case 3:
                    System.out.println("Enter Two Numbers:");
                    no1 = sc.nextInt();
                    no2 = sc.nextInt();
                    System.out.println("Multiplication: " + (no1 * no2));
                    break;

                case 4:
                    System.out.println("Enter Two Numbers:");
                    no1 = sc.nextInt();
                    no2 = sc.nextInt();
                    if (no2 != 0) {
                        System.out.println("Division: " + ((float) no1 / no2));
                    } else {
                        System.out.println("Error: Division by Zero");
                    }
                    break;

                case 5:
                    System.out.println("Enter Number:");
                    int n = sc.nextInt();
                    long fact = 1;
                    for (int j = 1; j <= n; j++) {
                        fact = fact * j;
                    }
                    System.out.println("Factorial of " + n + " is " + fact);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Wrong Choice!");
            }

        } while (ch != 6);

        sc.close();
    }
}