package com.collectioniteration;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;

public class EnumerationPractice {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();
        v.add(34);
        v.add(3434);
        v.add(43);
        v.add(56);
        v.add(346);
        v.add(23);
 
        Enumeration<Integer> e =v.elements();
        // e.hasMoreElements();
        // e.nextElement();

        while(e.hasMoreElements()){
            System.out.println(e.nextElement());
        }

        Hashtable <String,Integer> ht = new Hashtable<>();
        ht.put("india", 1234);

        Enumeration<Integer> eh=ht.elements();
        
        while (eh.hasMoreElements()) {
            System.out.println(eh.nextElement());
            
        }

        Properties pp = new Properties();
        pp.setProperty("user", "madhu");
        pp.setProperty("user1", "madhu");
        pp.setProperty("user2", "madhu");
        
        Enumeration<Object> pe =pp.elements();
        while (pe.hasMoreElements()) {
            System.out.println(pe.nextElement());
        }
    }

}
