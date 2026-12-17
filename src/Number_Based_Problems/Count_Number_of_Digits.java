package Number_Based_Problems;


import java.util.Scanner;

public class Count_Number_of_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        n = Math.abs(n);

        int count = 0;

        if(n == 0) {
            count = 1;
        } else {
            while(n != 0) {
                count++;
                n = n / 10;
            }
        }

        System.out.println(count);

    }
}

