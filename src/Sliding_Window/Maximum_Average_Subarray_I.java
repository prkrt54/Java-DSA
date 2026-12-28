package Sliding_Window;

import java.util.Arrays;
import java.util.Scanner;

public class Maximum_Average_Subarray_I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int k = sc.nextInt();
        int n = arr.length;
        int windowSum = 0;
        for(int i = 0; i < k; i++){
            windowSum += arr[i];
        }
        int ans = windowSum;
        for(int right = k; right < n; right++){
            windowSum = windowSum - arr[right - k] + arr[right];
            ans = Math.max(ans, windowSum);
        }
        System.out.println((double) ans/k);
    }
}
