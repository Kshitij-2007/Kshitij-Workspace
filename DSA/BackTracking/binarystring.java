// Problem: Generate binary strings using backtracking.

import java.util.*;
public class binarystring {
    void generate(String current,int n){
        if(current.length()==n){
            System.out.println(current);
            return;
        }
        generate(current+"0",n);
        generate(current+"1",n);
    }

    public static void main(String args[]){
        binarystring b=new binarystring();
        b.generate("",3);

    }
    
}
