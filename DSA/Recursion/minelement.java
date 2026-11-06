// Problem: Find the minimum array element recursively.

import java.util.*;
public class minelement {

    int run(int []a,int n){
        if(n==0){
            return a[0];
        }
        else{
            return Math.min(a[n],run(a,n-1));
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

        minelement m=new minelement();
        System.out.println(m.run(a,a.length-1));

    }
}
