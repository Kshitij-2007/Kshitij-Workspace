// Problem: Find a longest subarray whose sum is k.

import java.util.HashMap;
import java.util.Scanner;

public class logestsubarraywithsumk {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a[i] = sc.nextInt();
        }
        System.out.println("enter the number");
        int k=sc.nextInt();
        HashMap<Integer,Integer> h=new HashMap<>();
        int presum=0;
        int maxlen=0;
        for(int i=0;i<a.length;i++){
            presum=presum+a[i];
            if(presum==k){
                maxlen=i+1;
            }
            else if(h.containsKey(presum-k)){
                int len=i-h.get(presum-k);
                maxlen=Math.max(len,maxlen);


            }
            if(!h.containsKey(presum)){
                h.put(presum,i);

            }
        }
        System.out.println(maxlen);
}
}