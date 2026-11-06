// Problem: Calculate a factorial recursively.

import java.util.*;

public class factorial {

    int num;

    int run(int a){

        this.num = a;

        if(a == 0 || a == 1){
            return 1;
        }

        return a * run(a - 1);
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        factorial f = new factorial();

        System.out.println(f.run(n));
    }
}