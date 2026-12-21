package Number_Based_Problems;

import java.util.Scanner;

public class Sum_of_N_natural_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //brute force approach
        int sum = 0;
        for(int i = 1; i <= n; i++){
            sum += i;
        }
        System.out.println(sum);

        //Mathematical Formula = N(N+1)/2
        long a = sc.nextLong();
        long sum1 = a * (a+1) / 2;
        System.out.println(sum1);
    }
}
