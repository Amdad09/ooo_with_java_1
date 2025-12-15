package module2;

import java.util.Scanner;

public class AreaCalculateSwitSwitchCase {
    double base;
    double height;
    double length;
    double width;
    double radius;

    AreaCalculateSwitSwitchCase(double base, double height, int x) {
        this.base = base;
        this.height = height;
        System.out.println(0.5 * base * height);
    }
    
    AreaCalculateSwitSwitchCase(double width, double length) {
        this.width = width;
        this.length = length;
        System.out.println(width * length);
    }

    AreaCalculateSwitSwitchCase(double radius) {
        this.radius = radius;
        System.out.println(3.14 * radius * radius);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.print("Choice your case: ");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter radius value: ");
                    double radius = sc.nextDouble();
                    new AreaCalculateSwitSwitchCase(radius);
                    break;

                case 2:
                    System.out.print("Enter height value: ");
                    double height = sc.nextDouble();
                    System.out.print("Enter base value: ");
                    double base = sc.nextDouble();
                    new AreaCalculateSwitSwitchCase(base, height, 1);
                    break;

                case 3:
                    System.out.print("Enter width value: ");
                    double width = sc.nextDouble();
                    System.out.print("Enter length value: ");
                    double length = sc.nextDouble();
                    new AreaCalculateSwitSwitchCase(width, length);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
            sc.close();
       

    }
}
