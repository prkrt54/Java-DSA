package Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class Remove_duplicates_from_sorted_array_II {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        int i = 0;
        for(int j = 0; j < arr.length; j++){
            if(i < 2 || arr[j] != arr[i - 2]){
                arr[i] = arr[j];
                i++;
            }
        }
        System.out.println(i);
    }
}
