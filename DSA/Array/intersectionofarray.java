// Problem: Find common elements of two arrays.

import java.util.*;
public class intersectionofarray {
      
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> a=new ArrayList<>();

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            a.add( sc.nextInt());
        }
        int[] b = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.println("Enter the numbers:");
            b[i] = sc.nextInt();
        }

        HashSet<Integer> h=new HashSet<>(a);
        for(int i:b){
            if(!h.add(i)){
                h.remove(i);
                System.out.println(i);
            }

           
        }
         


        
        
    }
}


    

