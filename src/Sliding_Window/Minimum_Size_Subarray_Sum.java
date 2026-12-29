package Sliding_Window;

import java.util.Arrays;
import java.util.Scanner;

public class Minimum_Size_Subarray_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int target = sc.nextInt();

        int left = 0;
        int ans = Integer.MAX_VALUE;

        int windowSum = 0;
        for(int right = 0; right < arr.length; right++){
            windowSum += arr[right];
            while(windowSum >= target){
                int length = right - left + 1;
                ans = Math.min(ans, length);

                windowSum -= arr[left];
                left++;
            }
        }
        System.out.println(ans == Integer.MAX_VALUE? 0 : ans);
    }
}
