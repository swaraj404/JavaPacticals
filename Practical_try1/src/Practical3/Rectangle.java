package Practical3;


import java.util.Scanner;

class Rectangle1 {
    private double l, w, a;
    private String colour;

    Scanner sc = new Scanner(System.in);

    void get_length() {
        System.out.print("Enter the Length: ");
        l = sc.nextDouble();
    }

    void get_width() {
        System.out.print("Enter the Width: ");
        w = sc.nextDouble();
    }

    String get_colour() {
        System.out.print("Enter the Colour of Rectangle: ");
        colour = sc.next();
        return colour;
    }

    double find_area() {
        a = l * w;
        return a;
    }
}

public class Rectangle {

    public static void main(String[] args) {

        System.out.println("Enter the Dimensions of Rectangle 1");
        Rectangle1 rect1 = new Rectangle1();
        rect1.get_length();
        rect1.get_width();
        String str1 = rect1.get_colour();

        System.out.println("\nEnter the Dimensions of Rectangle 2");
        Rectangle1 rect2 = new Rectangle1();
        rect2.get_length();
        rect2.get_width();
        String str2 = rect2.get_colour();

        System.out.println("\n===== RESULT =====");
        System.out.println("Area of Rectangle 1: " + rect1.find_area());
        System.out.println("Colour of Rectangle 1: " + str1);

        System.out.println("Area of Rectangle 2: " + rect2.find_area());
        System.out.println("Colour of Rectangle 2: " + str2);

        if (rect1.find_area() == rect2.find_area() && str1.equals(str2)) {
            System.out.println("Matching Rectangle");
        } else {
            System.out.println("Non Matching Rectangle");
        }
    }
}