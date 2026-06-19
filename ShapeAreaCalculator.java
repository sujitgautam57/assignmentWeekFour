abstract class Shape {
    abstract double calculateArea();
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    double calculateArea() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Rectangle(5, 4);
        shapes[1] = new Circle(3);
        shapes[2] = new Triangle(6, 8);

        double totalArea = 0;

        for (int i = 0; i < shapes.length; i++) {
            double area = shapes[i].calculateArea();
            System.out.println("Area of shape " + (i + 1) + ": " + area);
            totalArea = totalArea + area;
        }

        System.out.println("Total area of all shapes: " + totalArea);
    }
}
