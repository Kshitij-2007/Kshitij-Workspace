// Problem: Find the k most frequent elements.

import java.util.*;

public class topkfreq {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the num of element");
        int n = sc.nextInt();

        int[] num = new int[n];

        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
        }

        System.out.println("enter the k:");
        int k = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int n1 : num) {
            map.put(n1, map.getOrDefault(n1, 0) + 1);
        }

        // convert keys to list
        List<Integer> list = new ArrayList<>(map.keySet());

        // sort by frequency (descending)
        Collections.sort(list, (a, b) -> map.get(b) - map.get(a));

        // print top k
        for (int i = 0; i < k; i++) {
            System.out.println(list.get(i));
        }

        sc.close();
    }
}