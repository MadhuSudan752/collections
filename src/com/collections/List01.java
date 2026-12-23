package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class List01 {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		
		l1.add(23);
		l1.add(45);
		l1.add(18);
		l1.add(37);
		l1.add(98);
		l1.add(34);
		l1.add(21);
		l1.add(0,230);
		
		System.out.println(l1);
		
		//l1.remove(21);//IndexOutBoundException
		
		
//		l1.add(10,23);//IndexOutBoundException
		
		System.out.println(l1);
		
		
//		for(int i=0;i<l1.size();i++) {
//			System.out.print(l1.get(i)+" ");
//		}
		
		
		ListIterator<Integer> ite=l1.listIterator();
		
		while(ite.hasNext()) {
			System.out.println(ite.next());
		}
		
		System.out.println("-------------------------------------------------------");
		while(ite.hasPrevious()) {
			
			System.out.println(ite.previous());
		}
		
		
		
		
		
		
	}

}
