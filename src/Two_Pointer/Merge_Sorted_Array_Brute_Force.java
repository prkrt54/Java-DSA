package Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class Merge_Sorted_Array_Brute_Force {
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
//        for(int i = 0; i < m; i++){
//            res[i] = arr1[i];
//        }
//        for(int i = 0; i < n; i++){
//            res[m+i] = arr2[i];
//        }
        System.arraycopy(arr1, 0, res, 0, m);
        System.arraycopy(arr2, 0, res, m, n);
        Arrays.sort(res);

        System.out.println(Arrays.toString(res));
    }
}
