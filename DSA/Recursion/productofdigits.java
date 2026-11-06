// Problem: Calculate the product of a number's digits recursively.


import java.util.Scanner;
public class productofdigits {
    

    int run(int n) {

        if (n == 0) {
            return 1;
        }

        return (n % 10) * run(n / 10);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        productofdigits f = new productofdigits();

        System.out.println(f.run(n));
    }
}

