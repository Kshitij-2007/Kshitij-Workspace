// Problem: Remove duplicate characters from a string.

import java.util.*;

public class removeduplicatechar {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        HashSet<Character> seen = new HashSet<>();
        StringBuilder ans = new StringBuilder();

        for(char ch : s.toCharArray()){

            if(seen.add(ch)){
                ans.append(ch);
            }
        }

        System.out.println(ans);
    }
}