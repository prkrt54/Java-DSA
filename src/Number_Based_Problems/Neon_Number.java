package Number_Based_Problems;

import java.util.Scanner;

public class Neon_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int square = n * n;
        int sum = 0;

        while(square != 0) {

            int lastDigit = square % 10;

            sum += lastDigit;

            square = square / 10;
        }

        if(sum == n) {
            System.out.println("Neon Number");
        }
        else {
            System.out.println("Not a Neon Number");
        }
    }
}
