import java.util.Scanner;

public class Rectangle {
    private double width;
    private double height;

    // Constructor using width and height
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public void scale(double k) {
        if (k > 0) {
            width *= k;
            height *= k;
        } else {
            System.out.println("Scale factor must be positive!");
        }
    }

    // Factory method: create rectangle from area and perimeter
    public static Rectangle fromAreaPerimeter(double area, double perimeter) {
        double sum = perimeter / 2.0; // w + h
        // Solve quadratic: x^2 - sum*x + area = 0
        double discriminant = sum * sum - 4 * area;

        if (discriminant < 0) {
            throw new IllegalArgumentException("No rectangle possible with given area and perimeter!");
        }

        double w = (sum + Math.sqrt(discriminant)) / 2.0;
        double h = sum - w;

        return new Rectangle(w, h);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User enters desired area and perimeter
        System.out.print("Enter desired area: ");
        double A = sc.nextDouble();

        System.out.print("Enter desired perimeter: ");
        double P = sc.nextDouble();

        try {
            Rectangle rect = Rectangle.fromAreaPerimeter(A, P);

            System.out.println("\nRectangle created:");
            System.out.println("Width = " + rect.width);
            System.out.println("Height = " + rect.height);
            System.out.println("Area = " + rect.area());
            System.out.println("Perimeter = " + rect.perimeter());

            // Example scaling
            rect.scale(2.0);
            System.out.println("\nAfter scaling by factor 2:");
            System.out.println("Width = " + rect.width);
            System.out.println("Height = " + rect.height);
            System.out.println("Area = " + rect.area());
            System.out.println("Perimeter = " + rect.perimeter());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}