package Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class Two_Sum_Return_Number {
    public static int[] twoSum(int[] arr, int target){
        Arrays.sort(arr);
        int i = 0, j = arr.length - 1;
        while(i < j){
            int sum = arr[i] + arr[j];
            if(sum == target){
                return new int[]{arr[i], arr[j]};
            }else if(sum < target){
                i++;
            }else{
                j--;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        System.out.println("Enter target: ");
        int target = sc.nextInt();

        System.out.println(Arrays.toString(twoSum(arr,target)));

    }
}
