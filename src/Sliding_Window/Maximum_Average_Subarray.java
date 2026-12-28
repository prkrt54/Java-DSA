package Sliding_Window;

import java.util.ArrayList;
import java.util.Scanner;

public class Maximum_Average_Subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0; i < size; i++){
            arr.add(sc.nextInt());
        }
        System.out.println(arr);

        int k = sc.nextInt();
        int n = arr.size();
        int windowSum = 0;

        for(int i = 0; i < k; i++){
            windowSum += arr.get(i);
        }
        int maxSum = windowSum;
        int ans = 0;
        for(int right = k; right < n; right++){
            windowSum = windowSum - arr.get(right - k) + arr.get(right);
            if(windowSum > maxSum){
                maxSum = windowSum;
                ans = right - k + 1;
            }
        }
        System.out.println(ans);
    }
}
