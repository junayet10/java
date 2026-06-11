abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    void area() {
        double r = 5;
        System.out.println("Area of Circle = " + (3.1416 * r * r));
    }
}

class Rectangle extends Shape {
    void area() {
        double length = 10;
        double width = 5;

        System.out.println("Area of Rectangle = " + (length * width));
    }
}

public class AbstractDemo {
    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.area();
        r.area();
    }
}