// Problem: Find the minimum eating speed needed to finish banana piles in time.

import java.util.*;

public class KokoEatingBananas {

    public static boolean canEat(int[] piles, int h, int speed) {

        long totalHours = 0;

        for (int pile : piles) {

            // Equivalent to Math.ceil((double) pile / speed)
            totalHours += (pile + speed - 1) / speed;

            // Optional optimization
            if (totalHours > h) {
                return false;
            }
        }

        return totalHours <= h;
    }

    public static int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        int answer = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canEat(piles, h, mid)) {

                answer = mid;

                // Try to find a smaller valid speed
                high = mid - 1;

            } else {

                // Need a higher speed
                low = mid + 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of piles: ");
        int n = sc.nextInt();

        int[] piles = new int[n];

        System.out.println("Enter bananas in each pile:");

        for (int i = 0; i < n; i++) {
            piles[i] = sc.nextInt();
        }

        System.out.print("Enter number of hours: ");
        int h = sc.nextInt();

        int result = minEatingSpeed(piles, h);

        System.out.println("Minimum eating speed = " + result);

        sc.close();
    }
}