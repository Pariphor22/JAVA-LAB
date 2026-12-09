class Shape {
    double calculateArea() { return 0; }
}

class Circle extends Shape {
    private double radius;
    Circle(double radius) { this.radius = radius; }

    @Override
    double calculateArea() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    private double length, width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea() { return length * width; }
}

public class Question15 {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.printf("Circle area: %.2f%n", circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
    }
}
