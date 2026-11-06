// Problem: Find the first non-repeating character in a string.

import java.util.*;

public class firstnonrepeating {

    public static void main(String args[]){
        System.out.println("enter the string");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        LinkedHashMap<Character,Integer> h=new LinkedHashMap<>();
        for(char i:s.toCharArray()){
            h.put(i,h.getOrDefault(i,0)+1);
        }
        for(char i:h.keySet()){
            if(h.get(i)==1){
                System.out.println(i);
                break;
            }
        }

        
}
}

