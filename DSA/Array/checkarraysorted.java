// Problem: Check whether an array is sorted.

import java.util.Scanner;

public class checkarraysorted {
        public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int flag=1;
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
            
        }
        for(int i=0;i<a.length-1;i++){
            if(a[i]>a[i+1]){
                System.out.println("false");
                flag=0;
                break;

            }
            
            }
            if(flag==1){
                System.out.println("True");
            }
        }


         }
    

