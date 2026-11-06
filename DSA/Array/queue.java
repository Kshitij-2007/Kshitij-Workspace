// Problem: Implement and demonstrate a queue.

import java.util.*;
public class queue {
    public static void main(String args[]){
        Queue <Integer> q=new LinkedList<>();
        q.offer(12);
        q.offer(13);
        q.offer(14);
        q.offer(15);
        System.out.println(q);
        System.out.println("It removes from the front");
        System.out.println(q.poll());
        System.out.println("it displays the first element");
        System.out.println(q.peek());


    }
}
