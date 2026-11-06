// Problem: Find the second-largest array element.

import java.util.Scanner;

public class secondlargest {

    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
       int large = Integer.MIN_VALUE;
       int sec=Integer.MIN_VALUE;
       for(int i=0;i<5;i++){
        if(large<a[i]){
            sec=large;
            large=a[i];
        }
        else{
            if(a[i]>sec && a[i]!=large){
                sec=a[i];

            }
        }
        }
    
       if(sec==-2147483648){
        System.out.println("-1");}
        else{
            System.out.println(large);System.out.println(sec);
        }

         }
    
}

