package GeeksForGeeks.Recursion;

import java.util.Scanner;

public class Binary_Search {
    public static boolean binarySearch(int arr[],int s,int e,int k){
        //base case
        if(s>e)
            return false;
        int mid = s+(e-s)/2;
        if(arr[mid] == k)
            return true;
        if(arr[mid]<k)
            return binarySearch(arr,mid+1,e,k);
        else
            return binarySearch(arr,s,mid-1,k);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {2,4,6,10,14,18};
        int size = 6;
        int key = 16;
        boolean ans = binarySearch(arr,0,5,key);
        if(ans) System.out.println("present");
        else System.out.println("not present");
    }
}
