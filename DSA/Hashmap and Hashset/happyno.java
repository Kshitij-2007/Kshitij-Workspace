// Problem: Determine whether a number is a happy number.

import java.util.*;

public class happyno {

    static int squaresum(int a) {
        int sum = 0;

        while (a != 0) {
            int digit = a % 10;
            sum += digit * digit;
            a = a / 10;
        }

        return sum;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the num");
        int n = sc.nextInt();

        HashSet<Integer> h = new HashSet<>();

        while (n != 1 && !h.contains(n)) {
            h.add(n);
            n = squaresum(n);
        }

        if (n == 1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not a Happy Number");
        }

        sc.close();
    }
}