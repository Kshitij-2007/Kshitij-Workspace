// Problem: Find a duplicate number in an array.

import java.util.*;
public class duplicatenum {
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
            if(!h.add(i)){
                System.out.println(i);
                h.remove(i);
            }
        }
    }
    
}
