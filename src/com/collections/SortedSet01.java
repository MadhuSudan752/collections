package com.collections;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSet01 {

	public static void main(String[] args) {
		
		SortedSet<String> ss=new TreeSet<String>();
		
		ss.add("Madhu");
		ss.add("Sudan");
		ss.add("Madhu");
		ss.add("Sudan");
		ss.add("Baddi");
		
		
		System.out.println(ss);
		
		SortedSet<Integer> s1= new TreeSet<>();
		
		s1.add(23);
		s1.add(28);
		s1.add(29);
		s1.add(24);
		s1.add(13);
		s1.add(64);
		s1.add(72);
		s1.add(43);
		
		System.out.println(s1);
		
		System.out.println(s1.first());
		System.out.println(s1.last());
		System.out.println(s1.tailSet(43));
		System.out.println(s1.headSet(43));
		System.out.println(s1.subSet(24, 64));
		
		System.out.println("***********************************");
		
		
		NavigableSet<Integer> ns=new TreeSet<>();
		
		ns.add(5);
		ns.add(8);
		ns.add(9);
		ns.add(2);
		ns.add(3);
		ns.add(1);
		
		System.out.println(ns);
		System.out.println(ns.floor(1));
		System.out.println(ns.ceiling(6));
		System.out.println(ns.lower(5));
		System.out.println(ns.higher(5));
		
		
	
		
		

	}

}
