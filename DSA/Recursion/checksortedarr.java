// Problem: Check recursively whether an array is sorted.

import java.util.Scanner;

public class checksortedarr {
    int run(int[]a,int n){
        if(n<1){
            return 1;
        }
        else if(a[n-1]>a[n]){
            return 0;
        }
        else{
            return run(a,n-1);
        }
    }
    public static void main(String args[]){
        System.out.println("enter the number of element");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        checksortedarr m=new checksortedarr();
        if(m.run(a,a.length-1)==1)
            System.out.println("sorted");
        else{
            System.out.println("not sorted");
        }

    }
}
    

