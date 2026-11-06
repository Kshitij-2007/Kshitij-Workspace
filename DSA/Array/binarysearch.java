// Problem: Search a sorted array for a target using binary search.


import java.util.*;
public class binarysearch {
    
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        int l=0;
        int target;
        System.out.println("enter the number12");
        target=sc.nextInt();
        int r=a.length-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(a[mid]==target){
                System.out.println(mid); 
                break;
            }
            else if(a[mid]<target){
                l=mid+1;
                
            }
            else{
                r=mid-1;
            }


        }


        
    }
}

