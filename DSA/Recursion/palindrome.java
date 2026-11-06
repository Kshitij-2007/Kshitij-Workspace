// Problem: Check whether the input is a palindrome.


    import java.util.Scanner;

public class palindrome {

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

        palindrome f = new palindrome();

        f.run(n);

        System.out.println(f.rev);
        if(f.rev==n){
            System.out.println("true");
        }
    }
}

