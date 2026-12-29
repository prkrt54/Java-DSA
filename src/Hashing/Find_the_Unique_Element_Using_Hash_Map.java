package Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Find_the_Unique_Element_Using_Hash_Map {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: arr){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int num: arr){
            if(map.get(num) == 1){
                System.out.println(num);
                break;
            }
        }
    }
}
