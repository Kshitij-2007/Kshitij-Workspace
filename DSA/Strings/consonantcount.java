// Problem: Count consonants in a string.

import java.util.Scanner;

public class consonantcount {
    
    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int count=0;
        for(char i:s.toLowerCase().toCharArray()){
            if("aeiou".indexOf(i)==-1){
                count++;
            }
        }System.out.println(count);
        sc.close();
}
}