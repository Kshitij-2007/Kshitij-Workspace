// Problem: Sort values using selection sort.

import java.util.*;
public class selectionsort {
    // in this sorting we find the min in the array and replace it at the front of the array
    public static void main(String args[]){
         int []arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.println("enter the number ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min]){
                min=j;
            }
        }
        int temp=arr[min];
        arr[min]=arr[i];
        arr[i]=temp;

    }System.out.println(Arrays.toString(arr));
    
}
}