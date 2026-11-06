// Problem: Find k elements closest to a target in a sorted array.

import java.util.*;

public class KClosestElements {

    public static List<Integer> findClosestElements(int[] arr, int k, int x) {

        int low = 0;
        int high = arr.length - k;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (x - arr[mid] > arr[mid + k] - x) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = low; i < low + k; i++) {
            result.add(arr[i]);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        System.out.print("Enter target x: ");
        int x = sc.nextInt();

        List<Integer> answer = findClosestElements(arr, k, x);

        System.out.println("K closest elements: " + answer);

        sc.close();
    }
}