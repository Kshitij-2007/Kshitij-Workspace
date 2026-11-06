// Problem: Check whether two strings are isomorphic.

import java.util.*;

public class IsomorphicStrings {

    static String getPattern(String s) {

        HashMap<Character, Integer> map = new HashMap<>();
        StringBuilder pattern = new StringBuilder();

        int num = 0;

        for(char ch : s.toCharArray()) {

            if(!map.containsKey(ch)) {
                map.put(ch, num++);
            }

            pattern.append(map.get(ch)).append(",");
        }

        return pattern.toString();
    }

    static boolean isIsomorphic(String s, String t) {

        return getPattern(s).equals(getPattern(t));
    }

    public static void main(String[] args) {

        String s = "paper";
        String t = "title";

        System.out.println(isIsomorphic(s, t));
    }
}