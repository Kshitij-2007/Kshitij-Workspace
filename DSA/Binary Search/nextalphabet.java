// Problem: Find the next alphabet character after a target in sorted input.

import java.util.Scanner;

public class nextalphabet {

    public static char nextGreatestLetter(char[] letters, char target) {

        int low = 0;
        int high = letters.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (letters[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return letters[low % letters.length];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of letters: ");
        int n = sc.nextInt();

        char[] letters = new char[n];

        System.out.println("Enter sorted letters:");

        for (int i = 0; i < n; i++) {
            letters[i] = sc.next().charAt(0);
        }

        System.out.print("Enter target letter: ");
        char target = sc.next().charAt(0);

        char answer = nextGreatestLetter(letters, target);

        System.out.println("Next alphabet: " + answer);

        sc.close();
    }
}