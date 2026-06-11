class Shape {
    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing Rectangle");
    }
}

public class ShapeDemo {
    public static void main(String[] args) {

        Shape s = new Shape();
        Circle c = new Circle();
        Rectangle r = new Rectangle();

        s.draw();
        c.draw();
        r.draw();
    }
}