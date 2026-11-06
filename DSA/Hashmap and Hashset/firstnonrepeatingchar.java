// Problem: Find the first non-repeating character.

import java.util.*;

public class firstnonrepeatingchar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        HashMap<Character, Integer> h = new HashMap<>();

        // Step 1: Count frequencies
        for (char ch : str.toCharArray()) {
            h.put(ch, h.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find first non-repeating character
        for (int i = 0; i < str.length(); i++) {

            if (h.get(str.charAt(i)) == 1) {

                System.out.println("Index: " + i);
                System.out.println("Character: " + str.charAt(i));

                sc.close();
                return;
            }
        }

        System.out.println("No non-repeating character found.");

        sc.close();
    }
}