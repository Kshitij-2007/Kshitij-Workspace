// Problem: Check an array for duplicate elements.

import java.util.*;
public class duplicate {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        HashSet <Integer> h=new HashSet<>();
        for(int i:nums){
            if(!h.add(i)){
                System.out.println("the duplicate number is"+i);
            }

        }
    }
    
}
