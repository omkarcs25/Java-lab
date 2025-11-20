package lab_files;

import java.util.*;

// Abstract class
abstract class Shape {
    int dim1, dim2;

    Shape(int d1, int d2) {
        dim1 = d1;
        dim2 = d2;
    }

    abstract void printArea();
}

// Rectangle class
class Rectangle extends Shape {
    Rectangle(int length, int breadth) {
        super(length, breadth);
    }

    void printArea() {
        double area = dim1 * dim2;
        System.out.println("Area of Rectangle = " + area);
    }
}

// Triangle class
class Triangle extends Shape {
    Triangle(int base, int height) {
        super(base, height);
    }

    void printArea() {
        double area = 0.5 * dim1 * dim2;
        System.out.println("Area of Triangle = " + area);
    }
}

// Circle class
class Circle extends Shape {
    Circle(int radius) {
        super(radius, 0);
    }

    void printArea() {
        double area = Math.PI * dim1 * dim1;
        System.out.println("Area of Circle = " + area);
    }
}

// Main class
public class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth of rectangle: ");
        int l = sc.nextInt();
        int b = sc.nextInt();

        System.out.print("Enter base and height of triangle: ");
        int base = sc.nextInt();
        int h = sc.nextInt();

        System.out.print("Enter radius of circle: ");
        int r = sc.nextInt();

        Rectangle rect = new Rectangle(l, b);
        Triangle tri = new Triangle(base, h);
        Circle cir = new Circle(r);

        System.out.println();
        rect.printArea();
        tri.printArea();
        cir.printArea();

        sc.close();
    }
}
