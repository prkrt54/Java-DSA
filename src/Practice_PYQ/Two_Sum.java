package Practice_PYQ;

import java.util.Arrays;
import java.util.Scanner;

public class Two_Sum {
    public static int[] twoSum(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int target = sc.nextInt();

        System.out.println(Arrays.toString(twoSum(arr, target)));
    }
}
