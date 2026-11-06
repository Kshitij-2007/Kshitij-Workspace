// Problem: Reverse a string.

import java.util.*;
public class reversestring{
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String rev=new StringBuilder(s).reverse().toString();
        System.out.println(rev);


    }
}