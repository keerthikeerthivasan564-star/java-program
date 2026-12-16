
abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        super("Circle");
        radius = r;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double l, b;

    Rectangle(double l, double b) {
        super("Rectangle");
        this.l = l;
        this.b = b;
    }

    double area() {
        return l * b;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double b, double h) {
        super("Triangle");
        base = b;
        height = h;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6)
        };

        double max = 0;
        String largest = "";

        for (Shape s : shapes) {
            double a = s.area();
            System.out.println(s.name + ": " + a);

            if (a > max) {
                max = a;
                largest = s.name;
            }
        }

        System.out.println("Largest Shape: " + largest);
    }
}

