package collections.com;

import java.util.*;

public class QueuePractice {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // Queue<Integer> pq = new PriorityQueue<>();//both are same
        pq.add(5);
        pq.offer(6);
        pq.offer(3);
        pq.offer(1);
        pq.offer(0);
        pq.add(56);
       // System.out.println(pq);
        // System.out.println(pq.peek());
        // System.out.println(pq.remove());
        // System.out.println(pq.remove());

        
       // System.out.println(pq);


        // while(!pq.isEmpty()){
        //     System.out.println(pq.poll());
        // }

    }
}
