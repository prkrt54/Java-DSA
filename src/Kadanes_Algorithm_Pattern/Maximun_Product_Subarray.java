package Kadanes_Algorithm_Pattern;

import java.util.Arrays;
import java.util.Scanner;

public class Maximun_Product_Subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int minEnding = arr[0];
        int maxEnding = arr[0];
        int ans = arr[0];
        for(int i = 1; i < arr.length; i++){
            int v1 = arr[i];
            int v2 = minEnding * arr[i];
            int v3 = maxEnding * arr[i];

            maxEnding = Math.max(v1, Math.max(v2, v3));
            minEnding = Math.min(v1, Math.min(v2, v3));

            ans = Math.max(ans, maxEnding);
        }
        System.out.println(ans);
    }
}
