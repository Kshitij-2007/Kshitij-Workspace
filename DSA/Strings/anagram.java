// Problem: Check whether two strings are anagrams.

import java.util.Scanner;
import java.util.Arrays;

public class anagram {

    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("enter the string 2");
        String s1=sc.nextLine();
        char []a=s.toCharArray();
        char []b=s1.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        System.out.println(Arrays.equals(a,b));
        sc.close();
        
}
}