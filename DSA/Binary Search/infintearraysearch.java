// Problem: Search for a target in a conceptual unbounded sorted array.

import java.util.Scanner;

public class infintearraysearch {
    public static int binarysearch(int []arr,int low,int high,int target){
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                low=mid+1;

            }
            else{
                high=mid-1;

            }
        }
        return -1;
    }
    public static int range(int []arr,int target){
        int low=0;int high=1;
        while(high<arr.length-1 && arr[high]<target){
            low=high+1;
            high=high*2;
        }
        high=Math.min(high,arr.length-1);
        return binarysearch(arr,low,high,target);
    }
    public static void main(String args[]){
            Scanner sc = new Scanner(System.in);

    System.out.print("Enter number of elements: ");
    int n = sc.nextInt();

    int[] arr = new int[n];

    System.out.println("Enter " + n + " sorted elements:");

    for (int i = 0; i < n; i++) {
        arr[i] = sc.nextInt();
    }

    System.out.print("Enter target element: ");
    int target = sc.nextInt();

    int index = range(arr, target);

    if (index != -1) {
        System.out.println("Element found at index: " + index);
    } else {
        System.out.println("Element not found");
    }

    sc.close();
}
    }

