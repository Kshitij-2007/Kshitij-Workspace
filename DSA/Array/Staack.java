// Problem: Implement and demonstrate a stack.

import java.util.Stack;

public class Staack {
    public static void main(String args[]){
        Stack<Integer>s=new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        System.out.println(s);
         System.out.println(s.pop());
         System.out.println("it removes from last");
         System.out.println(s.peek());
         System.out.println("it peek the last element from last");
    }

}
