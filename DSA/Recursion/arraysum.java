// Problem: Find the sum of array elements recursively.

import java.util.*;

public class arraysum {

    int run(int[] a, int n) {

        if(n == 0) {
            return 0;
        }

        return a[n - 1] + run(a, n - 1);
    }

    int run(int[] a, int n) {

        if(n == 0) {
            return 0;
        }

        return a[n - 1] + run(a, n - 1);
    }