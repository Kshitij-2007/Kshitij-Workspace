// Problem: Find a missing number in a sequence.

import java.util.*;
public class findmissingno {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num element");
        int n=sc.nextInt();
        int []nums=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("enter the element");
            nums[i]=sc.nextInt();
        }
        HashSet<Integer> h=new HashSet<>();
        for(int i:nums){
            h.add(i);
        }
        for(int i=0;i<=n;i++){
            if(!h.contains(i)){
                System.out.println(i);
            }
        }

    }
    
}
