// Problem: Find common elements of two collections.

import java.util.*;
public class intersection {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.print("Enter number of elements2: ");
        int n1 = sc.nextInt();

        int[] nums = new int[n];
        int [] nums1=new int[n1];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        for( int i=0;i<n1;i++){
            nums1[i]=sc.nextInt();
        }
        HashSet<Integer> h=new HashSet<>();
        for(int i:nums){
            h.add(i);
        }
        for(int i:nums1){
            if(!h.add(i)){
                System.out.println(i);
                h.remove(i);
            }
        }


    }
    
}
