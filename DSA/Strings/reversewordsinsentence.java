// Problem: Reverse the order of words in a sentence.

import java.util.*;
public class reversewordsinsentence {
    public static void main(String args[]){
        System.out.println("enter the string ");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String []words=s.split("\\s+");
        for(int i = 0; i < words.length; i++){
            words[i] = new StringBuilder(words[i]).reverse().toString();
}
        for(String i:words){
        System.out.println(i);}


    }
}
