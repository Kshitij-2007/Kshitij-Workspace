// Problem: Check whether a sentence is a pangram.

import java.util.Scanner;

public class panagram {
   
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        for(char ch='a';ch<'z';ch++){
            if(s.indexOf(ch)==-1){
                System.out.println("flase");
                break;

            }
        }

}
}
