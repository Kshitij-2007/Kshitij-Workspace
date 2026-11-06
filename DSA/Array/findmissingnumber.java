// Problem: Find the missing number in a sequence.

import java.util.Scanner;

public class findmissingnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        int sum=5*6/2;
        int suma=0;
        for(int i=0;i<5;i++){
            suma=a[i]+suma;

        }
        int num=sum-suma;
        System.out.println(num);
}
}