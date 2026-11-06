// Problem: Find the integer nth root of a number.

import java.util.*;
public class nthroot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number");
        int n = sc.nextInt();
        System.out.println("the root");
        int num= sc.nextInt();


        int l = 1;
        int r = n;
        int ans = 0;

        while(l <= r) {
            int mid = l + (r - l) / 2;

            if((long)Math.pow(mid,num) <= n) {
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

