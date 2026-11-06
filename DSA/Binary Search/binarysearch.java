// Problem: Search a sorted array for a target using binary search.

import java.util.*;
public class binarysearch{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
                System.out.println("enter the number of elements");
                int num=sc.nextInt();
                int arr[]=new int[num];
                int t;
                System.out.println("enter the target");
                t=sc.nextInt();
                for(int i=0;i<num;i++){
                    arr[i]=sc.nextInt();
                }
                int l=0;
                int r=arr.length-1;
                
                while(l<=r){
                    int mid=(l+r)/2;
                    if(arr[mid]==t){
                        System.out.println(mid);
                        break;
                    }
                    else if(arr[mid]>t){
                        r=mid-1;
                    }
                    else{
                        l=mid+1;
                    }
                }


    }
}