// Problem: Find the integer square root using binary search.

import java.util.Scanner;

public class squareroot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number");
        int n = sc.nextInt();

        int l = 1;
        int r = n;
        int ans = 0;

        while(l <= r) {
            int mid = l + (r - l) / 2;

            if((long)mid * mid <= n) {
                ans = mid;
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }

        System.out.println("Square Root = " + ans);
    }
}