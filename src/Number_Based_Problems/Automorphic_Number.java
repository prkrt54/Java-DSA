package Number_Based_Problems;


import java.util.Scanner;

public class Automorphic_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long square = (long) n * n;
        int temp = n;
        long divisor = 1;

        while(temp != 0) {
            divisor *= 10;
            temp /= 10;
        }

        if(square % divisor == n) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not Automorphic Number");
        }

        sc.close();
    }
}

