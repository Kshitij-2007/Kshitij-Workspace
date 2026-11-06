// Problem: Print numbers from n down to 1 recursively.

    import java.util.Scanner;

public class printnto1 {


    void run(int n) {

        if (n == 0) {
            return;
        }
System.out.println(n);
        run(n - 1);

        
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        printnto1 f = new printnto1();

        f.run(n);
    }
}

