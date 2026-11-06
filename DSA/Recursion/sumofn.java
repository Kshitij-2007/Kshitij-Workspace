// Problem: Calculate the sum of the first n natural numbers recursively.

import java.util.*;
public class sumofn {
    int run(int n) {

        if(n == 0)
            return 0;

        if(n == 1)
            return 1;

        return n + run(n - 1);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        sumofn f = new sumofn();

        System.out.println(f.run(n));
    }
}

