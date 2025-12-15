package module1;
// prime number 

import java.util.Scanner;

class Prime{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a valid number: ");
        int num = sc.nextInt();
        sc.close();
        boolean isPrime = true;
        for (int i = 2; i < num / 2; i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            } 
        }
        if(isPrime && num > 1)
            System.out.println(num + " is a prime number");
        else {
            System.out.println(num+" is not a prime number.");
        }
    }
}