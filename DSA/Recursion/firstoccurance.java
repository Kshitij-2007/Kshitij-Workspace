// Problem: Find the first occurrence of a target.

import java.util.Scanner;

public class firstoccurance {

    int run(int[] a, int n, int t) {

        if (n == a.length) {
            return -1;
        }

        if (a[n] == t) {
            return n;
        }

        return run(a, n + 1, t);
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

        firstoccurance l = new firstoccurance();

        int result = l.run(a, 0, t);

        if (result == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at index " + result);
        }
    }
}