// Problem: Find two array elements that add up to a target.

import java.util.*;

public class twosum {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }

        System.out.println("Enter the target:");
        int target = sc.nextInt();

        HashMap<Integer, Integer> h = new HashMap<>();

        for(int i = 0; i < a.length; i++) {

            int need = target - a[i];

            if(h.containsKey(need)) {
                System.out.println(h.get(need) + " " + i);
                return;
            }

            h.put(a[i], i);
        }

        System.out.println("No pair found");
    }
}