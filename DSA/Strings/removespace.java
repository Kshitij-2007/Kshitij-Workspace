// Problem: Remove spaces from a string.

import java.util.Scanner;

public class removespace {
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String res=s.replace(" ","");
        System.out.println(res);
    
}
}