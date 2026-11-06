// Problem: Rotate an array left by k positions.

import java.util.Scanner;

public class leftrotatebyk {

    public static void reverse(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[7];
        System.out.println("Enter 7 elements:");
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter k: ");
        int k = sc.nextInt();
        k = k % arr.length;
        reverse(arr, 0, k - 1);        
        reverse(arr, k, arr.length - 1);        
        reverse(arr, 0, arr.length - 1);
        System.out.println("Array after left rotation:");
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}