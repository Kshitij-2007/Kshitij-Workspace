// Problem: Find a duplicate number in an array.

import java.util.*;

public class findduplicatenum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        HashSet<Integer> h=new HashSet<>();
        for(int i:a){
            if(!h.add(i))
            {
                System.out.println(i);
                break;
            }
            
        }

}
}
