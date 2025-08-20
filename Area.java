import java.util.*;

// Abstract class
abstract class Shape {
    abstract void calculateArea();
}

// Circle class
class Circle extends Shape {
    // Make Scanner a static member so it's shared
    static Scanner s = new Scanner(System.in);

    @Override
    void calculateArea() {
        System.out.println("Enter the radius of circle:");
        int radius = s.nextInt();

        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("Area of Circle: " + area);
    }
}

// Rectangle class
class Rectangle extends Shape {
    static Scanner s = new Scanner(System.in);

    @Override
    void calculateArea() {
        System.out.println("Enter the length of Rectangle:");
        int length = s.nextInt();

        System.out.println("Enter the width of Rectangle:");
        int width = s.nextInt();

        int area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
}


public class Area {
    public static void main(String[] args) {
        Shape circle = new Circle();
        circle.calculateArea();

        Shape rectangle = new Rectangle();
        rectangle.calculateArea();
    }
}
