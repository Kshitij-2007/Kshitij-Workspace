// Problem: Find the maximum amount obtainable without robbing adjacent houses.

import java.util.*;
public class houserobber {

    public static int rob(int[] nums, int i) {

        if (i == 0)
            return nums[0];

        if (i < 0)
            return 0;

        return Math.max(
                rob(nums, i - 1),
                nums[i] + rob(nums, i - 2)
        );
    }

    public static void main(String[] args) {

        int[] nums = {2, 7, 9, 3, 1};n

        System.out.println(rob(nums, nums.length - 1));
    }
}