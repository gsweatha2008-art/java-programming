class Shape {
    double area;
    void calculateArea() {
        System.out.println("Calculating Area");
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    @Override
    void calculateArea() {
        area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}
class Rectangle extends Shape {
    double length, breadth;
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    void calculateArea() {
        area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}
class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    void calculateArea() {
        area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}
public class area {
    public static void main(String[] args) {
        Shape s;
        Circle c = new Circle(8);
        Rectangle r = new Rectangle(5, 5);
        Triangle t = new Triangle(15, 6);
        s = c;
        s.calculateArea();
        s = r;
        s.calculateArea();
        s = t;
        s.calculateArea();
        if (c.area > r.area && c.area > t.area) {
            System.out.println("Circle has the largest area");
        }
        else if (r.area > c.area && r.area > t.area) {
            System.out.println("Rectangle has the largest area");
        }
        else if (t.area > c.area && t.area > r.area) {
            System.out.println("Triangle has the largest area");
        }
        else {
            System.out.println("Two or more shapes have equal largest areas");
        }
    }
}
