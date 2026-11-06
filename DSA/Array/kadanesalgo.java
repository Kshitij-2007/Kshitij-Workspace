// Problem: Find a maximum-sum contiguous subarray using Kadane's algorithm.


import java.util.*;
public class kadanesalgo {
    

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        int max=a[0];
        int cur=a[0];
        for(int i=1;i<a.length;i++){
            cur=Math.max(a[i],cur+a[i]);
            max=Math.max(max,cur);

        }
        System.out.println(max);
}
}