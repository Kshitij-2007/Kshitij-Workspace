// Problem: Find the longest substring without repeating characters.

import java.util.*;
public class logestsubstringwithoutrepeatingchar {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string:");
        String str=sc.nextLine();
        HashSet<Character> h=new HashSet<>();
        int left=0,max=0;
        for(int r=0;r<str.length();r++){
            if(h.contains(str.charAt(r))){
                h.remove(str.charAt(left));
                left++;
            }
            h.add(str.charAt(r));
             max=Math.max(r-left+1,max);
        }
        System.out.println(max);
    }
    
}
