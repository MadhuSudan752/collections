package collections.com;

import java.util.*;

public class SetPractice {
    String name;

    SetPractice(String name) {
        this.name = name;
    }

    public static void main(String[] args) {

      HashSet<Integer> ht = new HashSet<>();
   
      ht.add(34);
      ht.add(54);
      ht.add(5);
      ht.add(2);
      ht.add(2);
      ht.add(21);
      System.out.println(ht);


    //   HashMap<Integer,String> hm = new HashMap<>();
    //   hm.keySet();

    ht.remove(54);//return true or false

    ht.contains(2);//return boolean
    System.out.println(ht.size());

    for (Integer integer : ht) {
        System.out.println(integer);
    }

      LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
   
      lhs.add(34);
      lhs.add(54);
      lhs.add(5);
      lhs.add(2);
      lhs.add(2);
      lhs.add(21);
      System.out.println(lhs);


    //   HashMap<Integer,String> hm = new HashMap<>();
    //   hm.keySet();

    lhs.remove(54);//return true or false

    lhs.contains(2);//return boolean
    System.out.println(lhs.size());

    for (Integer integer : lhs) {
        System.out.println(integer);
    }



      TreeSet<Integer> ts = new TreeSet<>();
      //follow sorted order
   
      ts.add(34);
      ts.add(54);
      ts.add(5);
      ts.add(2);
      ts.add(2);
      ts.add(21);
      System.out.println(ts);


    //   HashMap<Integer,String> hm = new HashMap<>();
    //   hm.keySet();

    ts.remove(54);//return true or false

    ts.contains(2);//return boolean
    System.out.println(ts.size());

    for (Integer integer : ts) {
        System.out.println(integer);
    }



    
    }
}
