// Problem: Move zero values to the end of an array.

import java.util.Scanner;

public class movezerostoend {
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
            if(a[i]!=0){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                j++;

            }
        }
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        
            }


         }}
    

    

