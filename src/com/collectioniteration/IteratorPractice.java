package com.collectioniteration;

import java.util.*;

public class IteratorPractice {
    public static void main(String[] args) {
        List<Integer> al =new ArrayList<>();

        al.add(23);
        al.add(234);
        al.add(76);
        al.add(6);
        al.add(746);

        Iterator<Integer> ii=al.iterator();

        // while (ii.hasNext()) {
        //     System.out.println(ii.next());
            
        // }

        // while (ii.hasNext()) {
        //  ii.next();
        //  ii.remove();
            
        // }
        System.out.println(al);

        ii.next();
        ii.remove();//remove first element 
        System.out.println(al);


        //no direct access to map inteface classes

        Map<Integer,String> map = new Hashtable<>();
        map.put(1, "madhu");
        
        Iterator<Integer> i =map.keySet().iterator();
        Iterator<String> ival =map.values().iterator();
        while (i.hasNext() && ival.hasNext()) {
            System.out.println(i.next()+" "+ival.next());
            
        }


        

    }

}
