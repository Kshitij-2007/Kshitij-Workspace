// Problem: Search an array for a target using linear search.

import java.util.Scanner;

public class linearsearch {

    int run(int[] a, int n, int t) {

        if (n < 0) {
            return -1;
        }

        if (a[n] == t) {
            return n;
        }

        return run(a, n - 1, t);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the target:");
        int t = sc.nextInt();

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        linearsearch l = new linearsearch();

        int result = l.run(a, a.length - 1, t);

        if (result == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at index " + (result+1));
        }
    }
}