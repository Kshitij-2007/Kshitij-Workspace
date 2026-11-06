// Problem: Reverse an array.

import java.util.Scanner;

public class reversearray {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        int []ar=new int[5];
        for(int i=0;i<5;i++){
            ar[4-i]=a[i];

        }
        for(int i=0;i<5;i++){
            System.out.println(ar[i]);

        }
       
        }
       }

         
    



