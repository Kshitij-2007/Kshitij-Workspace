// Problem: Find the maximum subarray sum in a circular array.

import java.util.Scanner;

public class maxsumcirculararray {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        int total=0;

        int maxsum=a[0];
        int curmax=0;

        int curmin=a[0];
        int minsum=0;

        for(int i:a){
        curmax=Math.max(i,curmax+i);
        maxsum=Math.max(maxsum,curmax);
        curmin=Math.min(curmin,(curmin+i));
        minsum=Math.min(minsum,curmin);
        total=total+i;
        }
        if(maxsum<0){
            System.out.println(maxsum);

        }
        System.out.println(Math.min(maxsum,total-minsum));
}
}