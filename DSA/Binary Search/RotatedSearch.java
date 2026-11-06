// Problem: Search for a target in a rotated sorted array.

import java.util.Scanner;

public class RotatedSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter target");
        int target = sc.nextInt();

        int l = 0;
        int r = n - 1;

        while(l <= r) {

            int mid = l + (r - l) / 2;

            if(arr[mid] == target) {
                System.out.println("Found at index: " + mid);
                return;
            }            
            if(arr[l] <= arr[mid]) {

                if(target >= arr[l] && target < arr[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }

            else {

                if(target > arr[mid] && target <= arr[r]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }

        System.out.println("Not Found");
    }
}