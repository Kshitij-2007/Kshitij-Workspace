// Problem: Sort an array of color categories.

import java.util.Scanner;

public class sortcolors {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        int low=0;
        int high=a.length-1;
        int mid=0;
        while(mid<=high){
            if(a[mid]==0){
                int temp=a[low];
                a[low]=a[mid];
                a[mid]=temp;
                low++;
                mid++;



            }
            else if(a[mid]==1){
                mid++;

            }
            else{
                int temp=a[high];
                a[high]=a[mid];
                a[mid]=temp;
                high--;

            }
        }
        for(int x : a) {
            System.out.print(x + " ");
        }
    }
}

