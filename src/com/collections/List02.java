package com.collections;

import java.util.ArrayList;
import java.util.List;

public class List02 {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		
		l1.add(54);
		l1.add(65);
		l1.add(34);
		l1.add(76);
		l1.add(98);
		l1.add(23);
		l1.add(15);
		l1.add(76);
		
		
		
		System.out.println(l1);
		
		l1.set(1,32);
		
		System.out.println(l1);
		
		List<String> l2 = new ArrayList();
		
		l2.add("Banana");
		l2.add("Chikku");
		l2.add("Apple");
		l2.add("Goa");
		l2.add("Pineapple");
		l2.add("Mango");
		
		List<String> l3=new ArrayList<String>();
		
		l3.add("hff");
		l3.add("hff");
		l3.add("Mango");
		l3.add("Banana");
		l3.add("hff");
		
		
		l2.retainAll(l3);
		
		System.out.println(l2);
		
		

		
		
		
		
		
		
		
		
		
		
		
		
	}

}
