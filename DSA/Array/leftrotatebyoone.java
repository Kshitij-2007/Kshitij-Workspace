// Problem: Rotate an array left by one position.

import java.util.Scanner;

public class leftrotatebyoone {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        int temp = a[a.length - 1];

for(int i = a.length - 1; i > 0; i--){
    a[i] = a[i - 1];
}

a[0] = temp;

        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }

    }
}
