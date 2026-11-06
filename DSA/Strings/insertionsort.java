// Problem: Sort values using insertion sort.

import java.util.*;
public class insertionsort {
    // in this sorting method we find a sorted subarray in the array and add the elements in it 
    public static void main(String args[]){
        int []arr=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.println("enter the number ");
            arr[i]=sc.nextInt();
        }
        for(int i=1;i<arr.length;i++){
            for(int j=i;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                }
                else{ 
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
