// Problem: Count the frequency of array elements.

import java.util.*;

public class countfreq {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        HashMap <Integer,Integer>h=new HashMap<>();
        for(int i:a){
            h.put(i,h.getOrDefault(i,0)+1);
        }
System.out.println(h);
    
}
}