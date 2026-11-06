// Problem: Sort values using bubble sort.

import java.util.*;

public class bubblesort {
    // it starts by comparing adjacent elements and swap them if thay are in wrong order
    public static void main(String args[]){
        int []arr=new int[5];
        int count=0;
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.println("enter the number ");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    count++;
                }

            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(count);
    }

}
