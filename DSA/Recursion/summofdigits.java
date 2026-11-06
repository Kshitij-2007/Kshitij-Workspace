// Problem: Calculate the sum of a number's digits recursively.

import java.util.Scanner;

public class summofdigits {

    int run(int n) {

        if (n == 0) {
            return 0;
        }

        return (n % 10) + run(n / 10);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        summofdigits f = new summofdigits();

        System.out.println(f.run(n));
    }
}