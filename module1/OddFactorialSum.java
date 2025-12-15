package module1;
import java.util.Scanner;

public class OddFactorialSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a valid number: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter valus: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 1) {
                int fac = 1;
                for (int j = 1; j <= arr[i]; j++) {
                    fac *= j;
                }
                sum += fac;
            }
        }
        System.out.println(sum);
    }
}
