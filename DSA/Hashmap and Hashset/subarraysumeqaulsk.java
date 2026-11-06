// Problem: Count subarrays whose sum equals k.

import java.util.*;

public class subarraysumeqaulsk {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the num of element");
        int nu = sc.nextInt();

        int[] num = new int[nu];

        for (int i = 0; i < nu; i++) {
            num[i] = sc.nextInt();
        }

        System.out.println("enter k");
        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int n : num) {

            sum += n;

            count += map.getOrDefault(sum - k, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Number of subarrays = " + count);

        sc.close();
    }
}