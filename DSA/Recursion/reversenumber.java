// Problem: Reverse the digits of a number recursively.

import java.util.Scanner;

public class reversenumber {

    int rev = 0;

    void run(int n) {

        if (n == 0) {
            return;
        }

        rev = rev * 10 + (n % 10);

        run(n / 10);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        reversenumber f = new reversenumber();

        f.run(n);

        System.out.println(f.rev);
    }
}