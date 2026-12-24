package Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class Remove_duplicates_from_sorted_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        if(arr.length == 0){
            System.out.println(0);
            return;
        }

        int res = 1;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] != arr[res-1]){
                arr[res] = arr[i];
                res++;
            }
        }
        System.out.println(res);
    }
}
