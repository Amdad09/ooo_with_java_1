package module2;

import java.util.Scanner;

public class AreaCalculate {
    double base;
    double height;
    double length;
    double width;
    double radius;

    AreaCalculate(double base, double height, int x) {
        this.base = base;
        this.height = height;
        System.out.println(0.5 * base * height);
    }
    
    AreaCalculate(double width, double length) {
        this.width = width;
        this.length = length;
        System.out.println(width * length);
    }

    AreaCalculate(double radius) {
        this.radius = radius;
        System.out.println(3.14 * radius * radius);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // sc.close();
        System.out.print("Enter radius value: ");
        double radius = sc.nextDouble();
        AreaCalculate cirleArea = new AreaCalculate(radius);

        System.out.print("Enter height value: ");
        double height = sc.nextDouble();
        System.out.print("Enter base value: ");
        double base = sc.nextDouble();
        AreaCalculate triangleArea = new AreaCalculate(base, height,1);

        System.out.print("Enter width value: ");
        double width = sc.nextDouble();
        System.out.print("Enter length value: ");
        double length = sc.nextDouble();
        AreaCalculate rectangleArea = new AreaCalculate(width, length);

    }
}
