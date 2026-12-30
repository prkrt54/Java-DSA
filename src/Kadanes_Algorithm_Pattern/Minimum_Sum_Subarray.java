package Kadanes_Algorithm_Pattern;

import java.util.Arrays;
import java.util.Scanner;

public class Minimum_Sum_Subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int bestEnding = arr[0];
        int ans = arr[0];
        for(int i = 1; i < arr.length; i++){
            int v1 = bestEnding + arr[i];
            int v2 = arr[i];
            bestEnding = Math.min(v1, v2);
            ans = Math.min(ans, bestEnding);
        }
        System.out.println(ans);
    }
}
