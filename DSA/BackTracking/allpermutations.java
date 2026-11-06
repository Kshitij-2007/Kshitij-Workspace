// Problem: Generate permutations using backtracking.

import java.util.*;

public class allpermutations {

    void gen(String current, String str) {

        if (current.length() == str.length()) {
            System.out.println(current);
            return;
        }

        for (char ch : str.toCharArray()) {

            if (current.indexOf(ch) == -1) {  // not used yet
                gen(current + ch, str);
            }
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        allpermutations p = new allpermutations();

        p.gen("", str);
    }
}