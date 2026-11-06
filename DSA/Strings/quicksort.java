// Problem: Sort values using quicksort.

import java.util.*;
public class quicksort {
    //in this sorting method we find the pivot and then partion the array
    static void sort(int []a,int low,int high){
        if(low>=high)return;
        int pivot=a[high],i=low;
        for(int j=low;j<high;j++){
            if(a[j]<pivot){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                i++;
            }
        }
        a[high]=a[i];
        a[i]=pivot;;
        sort(a,low,i-1);
        sort(a,i+1,high);
    }
    public static void main(String args[]){
         int []arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.println("enter the number ");
            arr[i]=sc.nextInt();
        }
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
        }
    }
    

