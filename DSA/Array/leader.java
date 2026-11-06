// Problem: Find leaders in an array.

import java.util.*;

public class leader{

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }

        ArrayList<Integer> leaders = new ArrayList<>();

        int max = a[a.length - 1];
        leaders.add(max);

        for(int i = a.length - 2; i >= 0; i--) {

            if(a[i] >= max) {
                max = a[i];
                leaders.add(max);
            }
        }

        Collections.reverse(leaders);

        System.out.println(leaders);
    }
}