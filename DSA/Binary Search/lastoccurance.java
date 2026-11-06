// Problem: Find the last occurrence of a target.

import java.util.Scanner;

public class lastoccurance {
        public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements");
        int num = sc.nextInt();

        int arr[] = new int[num];

        System.out.println("Enter target");
        int t = sc.nextInt();

        for(int i = 0; i < num; i++) {
            arr[i] = sc.nextInt();
        }

        int l = 0;
        int r = arr.length - 1;
        int ans = -1;

        while(l <= r) {
            int mid = (l + r) / 2;

            if(arr[mid] == t) {
                ans = mid;
                l= mid + 1;
            }
            else if(arr[mid] > t) {
                r = mid - 1;
            }
            else {
                l = mid + 1;
            }
        }

        System.out.println("Last occurrence: " + ans);
    }
    
}
