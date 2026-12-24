package Number_Based_Problems;

import java.util.Scanner;

public class Check_if_a_Large_Number_is_Divisible_by_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int sum = 0;
        for(int i = 0; i < s.length(); i++){
            int digit = s.charAt(i) - '0';
            sum += digit;
        }
        System.out.println(sum % 9 == 0);
    }
}
