// Problem: Print substrings of a string.

import java.util.Scanner;

public class printingsubstrings {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                System.out.println(s.substring(i,j));

            }
        }
}
}