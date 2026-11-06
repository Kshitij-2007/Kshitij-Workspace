// Problem: Find the maximum array element recursively.

import java.util.*;

public class maxelement {

    int run(int[] a, int n) {

        if(n == 1) {
            return a[0];
        }

        return Math.max(a[n - 1], run(a, n - 1));
    }

    public static void main(String args[]) {

        int[] arr = {1, 2, 3, 4, 5};

        maxelement obj = new maxelement();

        System.out.println(obj.run(arr, arr.length));
    }
}