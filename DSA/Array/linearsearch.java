// Problem: Search an array for a target using linear search.

import java.util.*;

public class linearsearch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }

        System.out.println("Enter the number to search:");
        int num = sc.nextInt();

        int flag = 0;

        for(int i : a) {
            if(i == num) {
                flag = 1;
                break;
            }
        }

        if(flag == 1) {
            System.out.println("Found!!");
        } else {
            System.out.println("Not there :(");
        }
    }
}