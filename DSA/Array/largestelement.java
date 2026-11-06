// Problem: Find the largest element of an array.

import java.util.Scanner;
public class largestelement {
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        int j=0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=a[j]){
                a[++j]=a[i];
            }
        }
        for(int i=0;i<j-1;i++){
            System.out.println(a[i]);
            }


         }
    
}
