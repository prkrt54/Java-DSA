package Two_Pointer;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Two_Sum_Return_Index_Unsorted_Array {
    public static int[] twoSum(int[] arr, int target){

        //Brute force approach
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    //Hashing approach
    public static int[] twoSum1(int[] arr, int target){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            int secondElement = target - arr[i];
            if(map.containsKey(secondElement)){
                return new int[]{map.get(secondElement), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{};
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

        System.out.println(Arrays.toString(twoSum(arr, target)));

        System.out.println(Arrays.toString(twoSum1(arr, target)));

    }
}
