// Problem: Find the smallest element of an array.

import java.util.Scanner;

public class Smallestelement {

    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
       int small = Integer.MAX_VALUE;
       for(int i=0;i<5;i++){
        if(small>a[i]){
            small=a[i];
        }
       } System.out.println(small);

         }
    
}


