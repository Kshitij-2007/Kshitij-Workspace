// Problem: Calculate a power recursively.

import java.util.*;

public class powerofn {
    int run(int n,int num) {

        if(n == 0)
            return 1;

        if(n == 1)
            return num;

        return num * run(n - 1,num);
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int num=sc.nextInt();

        powerofn f = new powerofn();

        System.out.println(num+"^"+n+"="+f.run(n,num));
    }
}

