// Problem: Search for a target in a nearly sorted array.


import java.util.*;
public class nearlysortedarray {
    public static int  search(int []arr,int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            if (mid > low && arr[mid - 1] == target) {
                return mid - 1;
            }

            if (mid < high && arr[mid + 1] == target) {
                return mid + 1;
            }
            if(target>arr[mid]){
                low=mid+2;
            }
            else{
                high=mid-2;
            }
        }
        return -1;


    } 
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements of nearly sorted array:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        int index = search(arr, target);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
    }

