package module1;
import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer value: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter your values: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        
        for (int i = 0; i < n; i++) {
            boolean isOdd = true;
            if (arr[i] % 2 == 0) {
                isOdd = false;
            }
            if (isOdd) {
                System.out.println("Odd values: "+arr[i]+" ");
            } else {
                System.out.println("Even values: "+arr[i]+" ");
            }
        }
    }
}
