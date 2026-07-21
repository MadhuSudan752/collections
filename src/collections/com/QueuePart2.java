package collections.com;
import java.util.*;

public class QueuePart2 {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();
        
        pq.add(54);
        pq.offer(98);
        pq.offer(4);
        pq.offer(31);
        pq.add(3);
        pq.add(45);
        System.out.println(pq);

        System.out.println(pq.peek());

        System.out.println(pq);

        // System.out.println(pq.poll());
        // System.out.println(pq.remove());//pass the value also


        System.out.println(pq);
        System.out.println(pq.contains(3));

        // while (!pq.isEmpty()) {
        //     System.out.println(pq.poll());
        // }
        Queue<Integer> pq1 = new PriorityQueue<>(Comparator.reverseOrder());//priority high integer value
        System.out.println(pq.addAll(pq1));
        System.out.println(pq.containsAll(pq1));
        pq1.add(23);
        pq1.add(28);
        pq1.add(3);
        pq1.add(253);
        pq1.add(234);
        System.out.println(pq1);

        System.out.println(pq1.poll());



        Deque<String> aq = new LinkedList<>();//same operation on PriorityQueue

        aq.add("banana");
        aq.addFirst("cherry");
        aq.addLast("apple");
        aq.offer("kivi");
        aq.offerFirst("mango");
        aq.offerLast("goua");
        // order:mango cherry banana apple kivi goua
        System.out.println(aq); 
        // aq.removeLast();       
        System.out.println(aq); 

        
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        arrayDeque.add(533);
        arrayDeque.add(353);
        arrayDeque.add(3);
        arrayDeque.add(536);
        arrayDeque.add(543);
        arrayDeque.add(53);
        // arrayDeque.add(null);
        System.out.println(arrayDeque);//follw insertion order only









    }

}
