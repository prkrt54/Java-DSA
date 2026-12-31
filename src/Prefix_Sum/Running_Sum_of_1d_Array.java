package Prefix_Sum;

import java.util.Arrays;
import java.util.Scanner;

public class Running_Sum_of_1d_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int n = arr.length;
        int[] prefixArray = new int[n];

        prefixArray[0] = arr[0];// first element remains the same
        for(int i = 1; i < n; i++){
            prefixArray[i] = prefixArray[i-1] + arr[i];
        }
        System.out.println(Arrays.toString(prefixArray));
    }
}
