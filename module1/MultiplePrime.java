package module1;
import java.util.Scanner;

public class MultiplePrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a input value: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter "+n+" inputs: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        System.out.print("Primes are: ");
        for (int i = 0; i < n; i++) {

            if (arr[i] < 2) {
                continue;
            }

            boolean isPrime = true;

            for (int j = 2; j <= arr[i] / 2; j++) {
                if (arr[i] % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(arr[i]+" ");
            }
        }

    }
}