// Problem: Count words in a sentence.

import java.util.Scanner;

public class numofwords {
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String []words=s.trim().split("\\s+");
        System.out.println(words.length);
        
}
}