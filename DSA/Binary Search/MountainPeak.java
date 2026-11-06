// Problem: Find the peak in a mountain array.

import java.util.Scanner;

public class MountainPeak {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter mountain array:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int l = 0;
        int r = n - 1;

        // Binary search for peak
        while(l < r) {

            int mid = l + (r - l) / 2;

            // If we are on the increasing slope → move right
            if(arr[mid] < arr[mid + 1]) {
                l = mid + 1;
            }
            // If we are on the decreasing slope → move left
            else {
                r = mid;
            }
        }

        System.out.println("Peak index = " + l);
        System.out.println("Peak value = " + arr[l]);
    }
}