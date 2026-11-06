// Problem: Find the repeating and missing numbers in an array.

import java.util.*;

public class findingrepeating_missingnum {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];
        int xor=0;

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        for(int i:a){
            xor=xor^i;

        }
        System.out.println(xor);
        int bit = xor & (-xor);

    int x = 0, y = 0;

    for(int num : a){

        if((num & bit) != 0)
            x ^= num;
        else
            y ^= num;
    }

    System.out.println(x + " " + y);
}
}
