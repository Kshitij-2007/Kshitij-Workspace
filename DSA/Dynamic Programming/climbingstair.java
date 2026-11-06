// Problem: Count ways to climb stairs using dynamic programming.

import java.util.*;

public class climbingstair {

    public static int climbStairs(int n) {

        if (n <= 2) {
            return n;
        }

        return climbStairs(n - 1) + climbStairs(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of stairs: ");
        int n = sc.nextInt();

        int ways = climbStairs(n);

        System.out.println("The total number of ways are: " + ways);

        sc.close();
    }
}