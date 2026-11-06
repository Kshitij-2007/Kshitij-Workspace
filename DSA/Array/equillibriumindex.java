// Problem: Find an index with equal sums on both sides.

import java.util.Scanner;

public class equillibriumindex {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        int sum=0;
        for(int i:a){
            sum=sum+i;
        }
        int leftsum=0;
        for(int i=0;i<a.length;i++){
            int rightsum=sum-leftsum-a[i];
            if(leftsum==rightsum){
                System.out.println(i);
            }
            leftsum=leftsum+a[i];
        }
}
}