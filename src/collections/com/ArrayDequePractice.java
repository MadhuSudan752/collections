package collections.com;

import java.util.*;

public class ArrayDequePractice {
   public static void main(String[] args) {
      Deque<String> aq = new ArrayDeque<>();
      Deque<String> lq = new LinkedList<>();
      System.out.println(lq.size());

      aq.add("madhu");
      aq.offer("bandari");
      aq.offerFirst("sudan");
      aq.offerLast("angrajpally");
      aq.addFirst("banana");
      aq.addLast("apple");
      System.out.println(aq.poll());
      System.out.println(aq.peek());
      System.out.println(aq);

      lq.add("madhu");
      lq.offer("bandari");
      lq.offerFirst("sudan");
      lq.offerLast("angrajpally");
      lq.addFirst("banana");
      lq.addLast("apple");
      System.out.println(lq.poll());
      System.out.println(lq.peek());
      System.out.println(lq);

   }
}
