// Problem: Find the lower-bound position of a target in a sorted array.

import java.util.Scanner;

public class lowerbound {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements");
        int num = sc.nextInt();

        int arr[] = new int[num];

        System.out.println("Enter target");
        int t = sc.nextInt();

        System.out.println("Enter sorted array elements");
        for(int i = 0; i < num; i++) {
            arr[i] = sc.nextInt();
        }

        int l = 0;
        int r = arr.length - 1;
        int ans = arr.length; 

        while(l <= r) {
            int mid = l + (r - l) / 2;

            if(arr[mid] >= t) {
                ans = mid;
                r = mid - 1;   
            }
            else {
                l = mid + 1;
            }
        }

        if(ans == arr.length) {
            System.out.println("No lower bound exists in the array");
        } else {
            System.out.println("Lower bound index: " + ans);
            System.out.println("Lower bound value: " + arr[ans]);
        }

        sc.close();
    }
}