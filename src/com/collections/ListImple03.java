package com.collections;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
//ArrayList vs vector vs stack
//arraylist vs linkedlist

public class ListImple03 {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		ArrayList<Integer> al1 = new ArrayList<>();
		l1.add(64);
		l1.add(54);

		al1.add(62);

		System.out.println(l1.size());

		l1.addAll(al1);

		System.out.println(l1.size());

		System.out.println("*********************************************************");

		Vector<Integer> v1 = new Vector<Integer>();

		v1.addElement(1);
		v1.addElement(10);
		v1.addElement(11);
		v1.addElement(12);
		v1.addElement(13);
		v1.addElement(14);
		v1.addElement(15);
		v1.addElement(16);
		v1.add(17);

		Iterator<Integer> ite = v1.iterator();

//		while(ite.hasNext()) {
//			System.out.println(ite.next());
//		}

		Enumeration<Integer> en = v1.elements();
		
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
		
		
		
		
		

	}

}
