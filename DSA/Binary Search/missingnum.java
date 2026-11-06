// Problem: Find a missing number using binary search.

import java.util.*;
public class missingnum {
    public static int missingnum(int []arr){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==mid){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }return low;
    }
    public static void main(String args[]){
               Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println(
            "Enter " + n + " sorted elements (from 0 to n with one missing):"
        );

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = missingnum(arr);

        System.out.println("Missing number = " + missing);

        sc.close();

    }
}
