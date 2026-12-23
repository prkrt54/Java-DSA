package Number_Based_Problems;

import java.util.Scanner;

public class Sum_of_digits_in_given_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n >= 10){
            int sum = 0;
            while(n != 0){
                int lastDigit = n % 10;
                sum += lastDigit;
                n = n/10;
            }
            n = sum;
        }
        System.out.println(n);

        //another approach
        if(n == 0){
            System.out.println(0);
        }
        if(n % 9 == 0){
            System.out.println(9);
        }
        System.out.println(n % 9);
    }
}
