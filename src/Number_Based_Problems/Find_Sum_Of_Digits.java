package Number_Based_Problems;

import java.util.Scanner;

public class Find_Sum_Of_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        n = Math.abs(n);
        int sum = 0;
        while(n != 0){
            int lastDigit = n % 10;
            sum += lastDigit;
            n = n/10;
        }
        System.out.println(sum);
    }
}
