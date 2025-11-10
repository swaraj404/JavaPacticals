package practical8;

import java.io.*;

//Shape Interface
interface Shape {
 float pi = 3.14f;
 void area();
}

//Circle class implementing Shape
class Circle implements Shape {
 int r;

 Circle(int r) {
     this.r = r;
 }

 public void area() {
     System.out.println("Area of Circle = " + (pi * r * r));
 }
}

//Sphere class implementing Shape
class Sphere implements Shape {
 int r;

 Sphere(int r) {
     this.r = r;
 }

 public void area() {
     System.out.println("Area of Sphere = " + (4 * pi * r * r));
 }
}

//Main Class
public class shape {

 public static void main(String[] args) throws IOException {

     BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

     // Circle
     System.out.print("Enter radius for Circle: ");
     int r = Integer.parseInt(br.readLine());
     Shape s = new Circle(r);
     s.area();

     // Sphere
     System.out.print("\nEnter radius for Sphere: ");
     r = Integer.parseInt(br.readLine());
     s = new Sphere(r);
     s.area();
 }
}
