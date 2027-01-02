package Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Majority_Element_I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        HashMap<Integer, Integer> map = new HashMap<>();
        int threshold = arr.length/2;
        for(int num : arr){
            int count = map.getOrDefault(num, 0) + 1;
            if(count > threshold){
                System.out.println(num);
            }
            map.put(num, count);
        }
    }
}
