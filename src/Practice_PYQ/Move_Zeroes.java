package Practice_PYQ;

import java.util.Arrays;
import java.util.Scanner;

public class Move_Zeroes {
    public static void moveZeroes(int[] arr){
        int n = arr.length;
        int j = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] != 0){
                arr[j] = arr[i];
                j++;
            }
        }
        for(int i = j; i < n; i++){
            arr[i] = 0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        moveZeroes(arr);

        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
