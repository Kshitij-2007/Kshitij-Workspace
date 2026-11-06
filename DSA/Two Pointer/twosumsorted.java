// Problem: Find a target-sum pair in a sorted array using two pointers.

import java.util.*;

public class twosumsorted {

    public static int[] twosum(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 8, 10};
        int target = 10;

        int[] res = twosum(arr, target);

        System.out.println(Arrays.toString(res));
    }
}