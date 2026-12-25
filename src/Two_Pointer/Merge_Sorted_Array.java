package Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class Merge_Sorted_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        for(int i = 0; i < arr1.length; i++){
            arr1[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr1));

        int size2 = sc.nextInt();
        int[] arr2 = new int[size2];
        for(int i = 0; i < arr2.length; i++){
            arr2[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr2));

        int m = arr1.length;
        int n = arr2.length;

        int[] res = new int[m+n];
        int id = 0;

        int i = 0, j = 0;
        while(i < m && j < n){
            if(arr1[i] <= arr2[j]){
                res[id] = arr1[i];
                id++;
                i++;
            }else{
                res[id] = arr2[j];
                id++;
                j++;
            }
        }
        while(j < n){
            res[id] = arr2[j];
            id++;
            j++;
        }
        while (i < m){
            res[id] = arr1[i];
            id++;
            i++;
        }
        System.out.println(Arrays.toString(res));
    }
}
