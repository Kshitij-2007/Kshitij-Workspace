// Problem: Find duplicate characters in a string.

import java.util.*;

public class duplicatechar {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();

        HashSet<Character> seen = new HashSet<>();
        HashSet<Character> duplicates = new HashSet<>();

        for(char ch : s.toCharArray()) {

            if(!seen.add(ch)) {
                duplicates.add(ch);
            }
        }

        System.out.println(duplicates);
    }
}