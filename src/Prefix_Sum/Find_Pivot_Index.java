package Prefix_Sum;

import java.util.Arrays;
import java.util.Scanner;

public class Find_Pivot_Index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

         int n = arr.length;
         int[] prefix = new int[n];
         for(int i = 1; i < n; i++){
             prefix[i] = prefix[i-1] + arr[i-1];
         }

         int[] suffix = new int[n];
         for(int i = n-2; i >= 0; i--){
             suffix[i] = suffix[i+1] + arr[i+1];
         }

         for(int i = 0; i < n; i++) {
             if (prefix[i] == suffix[i]) {
                 System.out.println(i);
             }
         }
    }
}
