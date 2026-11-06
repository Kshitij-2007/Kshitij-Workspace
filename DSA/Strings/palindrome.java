// Problem: Check whether the input is a palindrome.

import java.util.Scanner;

public class palindrome {
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
         String rev=new StringBuilder(s).reverse().toString();
         if(s.equalsIgnoreCase(rev)){
            System.out.println("palindrome");
         }
         else{
            System.out.println(" not a palindrome");
         }
    }
    
}
