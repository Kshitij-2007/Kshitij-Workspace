// Problem: Calculate a Fibonacci number recursively.

import java.util.*;

public class fibonacci {

    int run(int n) {

        if(n == 0)
            return 0;

        if(n == 1)
            return 1;

        return run(n - 1) + run(n - 2);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        fibonacci f = new fibonacci();

        System.out.println(f.run(n));
    }
}