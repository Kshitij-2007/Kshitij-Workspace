// Problem: Convert lowercase characters to uppercase.

import java.util.Scanner;

public class lowertouppercase {
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String res=s.toUpperCase();
        System.out.println(res);

    
}
}