// Problem: Print numbers from 1 to n recursively.

    import java.util.Scanner;

public class print1ton {


    void run(int n) {

        if (n == 0) {
            return;
        }
        run(n - 1);
System.out.println(n);


        
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        print1ton f = new print1ton();

        f.run(n);
    }
}

