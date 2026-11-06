// Problem: Remove duplicate elements from a collection.

import java.util.*;
public class removeduplicate {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of elements");
        int n=sc.nextInt();
        int []num=new int[n];
        for(int i=0;i<n;i++){
            num[i]=sc.nextInt();
        }
        HashSet<Integer> h=new HashSet<>();
        for(int i:num){
            h.add(i);
        }
        System.out.println(h);
    }
    
}
