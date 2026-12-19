package Number_Based_Problems;


import java.util.Scanner;

public class Harshad_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;
        int sum = 0;

        while(n != 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }

        if(temp > 0 && temp % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not Harshad Number");
        }

        sc.close();
    }
}

