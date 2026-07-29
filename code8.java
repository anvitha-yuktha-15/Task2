abstract class Shape {
    abstract void calculateArea();
}

class Circle extends Shape {
    double r = 5;

    void calculateArea() {
        System.out.println("Area = " + (3.14 * r * r));
    }
}

class Rectangle extends Shape {
    int l = 5, b = 4;

    void calculateArea() {
        System.out.println("Area = " + (l * b));
    }
}

class Triangle extends Shape {
    int base = 6, height = 4;

    void calculateArea() {
        System.out.println("Area = " + (0.5 * base * height));
    }
}

class code8 {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.calculateArea();

        s = new Rectangle();
        s.calculateArea();

        s = new Triangle();
        s.calculateArea();
    }
}
