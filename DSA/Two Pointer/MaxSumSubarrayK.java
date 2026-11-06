// Problem: Find the maximum sum of a subarray of length k.

public class MaxSumSubarrayK {

    public static int maxSum(int[] arr, int k) {

        if (arr.length < k) {
            return -1;
        }

        int windowSum = 0;

        // first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        int left = 0;

        for (int right = k; right < arr.length; right++) {

            windowSum += arr[right];
            windowSum -= arr[left];

            left++;

            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        System.out.println(maxSum(arr, k));
    }
}