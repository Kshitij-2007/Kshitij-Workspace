// Problem: Merge two sorted arrays.

import java.util.Arrays;
import java.util.Scanner;

public class merging2sortedarr {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers1:");
            a[i] = sc.nextInt();
        }
        int[] b = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers2:");
            b[i] = sc.nextInt();}
            int n=a.length;
            int m=b.length;
            int []res=new int[n+m];
            int i=0,j=0,k=0;
            while(i<n && j<m){
                if(a[i]<b[j]){
                    res[k++]=a[i++];
                }
                else{
                    res[k++]=b[j++]; 

                }
                
            }
            while(i<n){
                    res[k++]=a[i++];    }
                while(j<m){
                    res[k++]=b[j++];
                } System.out.println(Arrays.toString(res));



}
}