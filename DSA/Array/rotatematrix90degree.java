// Problem: Rotate a matrix by 90 degrees.

import java.util.Scanner;

public class rotatematrix90degree {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[][] a = new int[3][3];

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print("Enter number: ");
                a[i][j]=sc.nextInt();
            }
        }

        // Transpose
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){

                int temp=a[i][j];
                a[i][j]=a[j][i];
                a[j][i]=temp;
            }
        }

        // Reverse rows
        for(int i=0;i<a.length;i++){

            int l=0;
            int r=a.length-1;

            while(l<r){

                int temp=a[i][l];
                a[i][l]=a[i][r];
                a[i][r]=temp;

                l++;
                r--;
            }
        }

        // Print rotated matrix
        System.out.println("Rotated Matrix:");

        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}