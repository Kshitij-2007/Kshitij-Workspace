// Problem: Check whether two strings are isomorphic.

import java.util.*;

public class isomorphicstr {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter string 1:");
        String str1 = sc.nextLine();

        System.out.println("enter string 2:");
        String str2 = sc.nextLine();

        if (str1.length() != str2.length()) {
            System.out.println("Not Isomorphic");
            return;
        }

        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < str1.length(); i++) {

            char c1 = str1.charAt(i);
            char c2 = str2.charAt(i);

            // str1 -> str2
            if (map1.containsKey(c1)) {
                if (map1.get(c1) != c2) {
                    System.out.println("Not Isomorphic");
                    return;
                }
            } else {
                map1.put(c1, c2);
            }

            // str2 -> str1
            if (map2.containsKey(c2)) {
                if (map2.get(c2) != c1) {
                    System.out.println("Not Isomorphic");
                    return;
                }
            } else {
                map2.put(c2, c1);
            }
        }

        System.out.println("Isomorphic");
    }
}