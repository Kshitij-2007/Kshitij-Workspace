// Problem: Find the longest run of consecutive ones.


    import java.util.*;
public class maxconseccutive1 {


    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<5;i++){
            System.out.println("enter the numbers:");
            int e=sc.nextInt();
            a[i]=e;
        }
        int count=0;
        int max=0;

        for(int i:a){
            if(i==1){
                count++;
                max=Math.max(max,count);

            }
            else{
                count=0;
            }
        }
        System.out.println(max);
    
}
}

