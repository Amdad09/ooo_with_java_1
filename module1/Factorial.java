package module1;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer value: ");
        int n = sc.nextInt();
        int fac = 1;
        sc.close();
        for (int i = 1; i <= n; i++) {
            fac *= i;
            System.out.print(fac + " ");
        }
    }
}
