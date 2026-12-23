package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collection02 {

	public static void main(String[] args) {

		Collection<String> fruites = new ArrayList<>();

		fruites.add("Apple");
		fruites.add("Banana");
		fruites.add("Dragon");
		fruites.add("Grapes");
		fruites.add("Chikku");
		fruites.add("Mango");
		fruites.add("Avakado");
		fruites.add("Tomoto");

//		for (String string : fruites) {
//			System.out.println(string);
//		}
		System.out.println("***************************************");

		Object[] obj = fruites.toArray();

		Iterator<String> ite = fruites.iterator();

		System.out.println("*****************************************");

		while (ite.hasNext()) {
			
			System.out.println(ite.next());

//			if (ite.next().equals("Avakado")) {
//				ite.remove();
//			}
		}
		
		System.out.println("*****************************************");
		
		while (ite.hasNext()) {
			
			System.out.println(ite.next());
			
		}
		
		
		
	}

}
