// Problem: Find the largest word in a sentence.

import java.util.*;

public class largestword {
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String large="";
        String []arr=s.split("\\s+");
        for(String a:arr){
            if(a.length()>large.length()){
                large=a;
            }
        }
        System.out.println(large);
}
}