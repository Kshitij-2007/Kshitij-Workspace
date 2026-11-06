// Problem: Find the minimum day needed to make the required bouquets.

import java.util.*;

public class MinimumDaysToMakeBouquets {

    // Check if it is possible to make m bouquets by 'day'
    public static boolean canMake(int[] bloomDay, int m, int k, int day) {

        int bouquets = 0;
        int flowers = 0;

        for (int bloom : bloomDay) {

            // Flower has bloomed
            if (bloom <= day) {

                flowers++;

                // Enough adjacent flowers for one bouquet
                if (flowers == k) {
                    bouquets++;
                    flowers = 0;   // Reset because flowers can't be reused
                }

            } else {

                // Adjacency breaks here
                flowers = 0;
            }
        }

        return bouquets >= m;
    }

    public static int minDays(int[] bloomDay, int m, int k) {

        // Not enough flowers overall
        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        // Find search space
        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        int answer = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canMake(bloomDay, m, k, mid)) {

                answer = mid;

                // Try smaller day
                high = mid - 1;

            } else {

                // Need more days
                low = mid + 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of flowers: ");
        int n = sc.nextInt();

        int[] bloomDay = new int[n];

        System.out.println("Enter bloom days:");

        for (int i = 0; i < n; i++) {
            bloomDay[i] = sc.nextInt();
        }

        System.out.print("Enter number of bouquets (m): ");
        int m = sc.nextInt();

        System.out.print("Enter flowers per bouquet (k): ");
        int k = sc.nextInt();

        int result = minDays(bloomDay, m, k);

        System.out.println("Minimum days required = " + result);

        sc.close();
    }
}