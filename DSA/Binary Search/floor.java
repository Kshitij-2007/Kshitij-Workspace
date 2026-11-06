// Problem: Find the floor of a target in a sorted array.

import java.util.Scanner;

public class floor{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted array elements");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter target");
        int target = sc.nextInt();

        int floor = -1;
        int ceiling = -1;

        // Find Floor
        int l = 0;
        int r = n - 1;

        while(l <= r) {
            int mid = l + (r - l) / 2;

            if(arr[mid] <= target) {
                floor = arr[mid];
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        System.out.println("Floor = " + floor);
    }}