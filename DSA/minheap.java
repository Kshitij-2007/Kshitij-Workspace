// Problem: Implement and demonstrate a min heap.

import java.util.*;
public class minheap {
    public static void main(String args[]){
        PriorityQueue<Integer> p=new PriorityQueue<>();
        p.add(30);
        p.add(10);
        p.add(20);
        System.out.println(p);
        System.out.println(p.peek());
        System.out.println(p.poll());
    }
    
}
