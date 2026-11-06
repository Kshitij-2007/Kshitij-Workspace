// Problem: Find a majority element in an array.


import java.util.*;
public class majorityelement {
  


    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }   
        int count=0;
        int cand=0;
        for(int num:a){
            if(count==0){
                cand=num;

            }
            count=+(num==cand?1:-1);

        }
        System.out.println(cand);
}

}
    

