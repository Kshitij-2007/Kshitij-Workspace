// Problem: Maximize the minimum distance when placing cows in stalls.

import java.util.*;

public class aggressivecows {

    public static boolean canPlace(int[] stalls, int k, int dist) {

        int cowsPlaced = 1;
        int lastPos = stalls[0];

        for (int i = 1; i < stalls.length; i++) {

            if (stalls[i] - lastPos >= dist) {

                cowsPlaced++;
                lastPos = stalls[i];

                if (cowsPlaced == k) {
                    return true;
                }
            }
        }

        return false;
    }

    public static int aggressiveCows(int[] stalls, int k) {

        Arrays.sort(stalls);

        int low = 1;
        int high = stalls[stalls.length - 1] - stalls[0];

        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canPlace(stalls, k, mid)) {

                ans = mid;
                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stalls: ");
        int n = sc.nextInt();

        int[] stalls = new int[n];

        System.out.println("Enter stall positions:");

        for (int i = 0; i < n; i++) {
            stalls[i] = sc.nextInt();
        }

        System.out.print("Enter number of cows: ");
        int k = sc.nextInt();

        int result = aggressiveCows(stalls, k);

        System.out.println("Maximum minimum distance = " + result);

        sc.close();
    }
}