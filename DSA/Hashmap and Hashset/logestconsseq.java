// Problem: Find the length of a longest consecutive sequence.

import java.util.*;

public class logestconsseq {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the num of element");
        int n = sc.nextInt();

        int[] num = new int[n];

        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
        }

        HashSet<Integer> h = new HashSet<>();

        for (int i : num) {
            h.add(i);
        }

        int maxLen = 0;

        for (int i : num) {

            if (!h.contains(i - 1)) {   

                int curr = i;
                int len = 1;

                while (h.contains(curr + 1)) {
                    curr++;
                    len++;
                }

                maxLen = Math.max(maxLen, len);
            }
        }

        System.out.println(maxLen);

        sc.close();
    }
}