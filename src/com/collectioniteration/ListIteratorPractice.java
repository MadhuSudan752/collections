package com.collectioniteration;

import java.util.ListIterator;
import java.util.Vector;

public class ListIteratorPractice {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>();
        v.add(34);
        v.add(3434);
        v.add(43);
        v.add(56);
        v.add(346);
        v.add(23);
        
        ListIterator<Integer> li = v.listIterator();
        li.add(243433);
        while (li.hasNext()) {
            System.out.println(li.next());

        }
        System.out.println();
        while (li.hasPrevious()) {
            System.out.println(li.previous());

        }
        System.out.println(v);

    }

}
