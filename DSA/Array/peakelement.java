// Problem: Find a peak element in an array.

import java.util.*;

public class peakelement {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }

        int l = 0;
        int r = a.length - 1;

        while(l < r) {

            int mid = (l + r) / 2;

            if(a[mid] < a[mid + 1]) {
                l = mid + 1;
            }
            else {
                r = mid;
            }
        }

        System.out.println("Peak element: " + a[l]);
    }
}