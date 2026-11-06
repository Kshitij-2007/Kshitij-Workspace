// Problem: Reverse an array.

import java.util.Scanner;

public class reversearray {

    void run(int[] arr, int start, int end) {

        if(start >= end) {
            return;
        }

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        run(arr, start + 1, end - 1);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        int[] a = new int[n];

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        reversearray r = new reversearray();

        r.run(a, 0, a.length - 1);

        System.out.println("Reversed array:");

        for(int x : a) {
            System.out.print(x + " ");
        }
    }
}