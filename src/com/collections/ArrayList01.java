package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayList01 {

	public static void main(String[] args) {
		
		
		List<Integer> ll=new ArrayList<Integer>(Arrays.asList(1,2,3,4));
		
//		ll.add(Arrays.asList(1,2,3,4));
		
		
		
		List<Integer> l1 = new ArrayList<>();
		
		
		
		l1.add(43);
		l1.add(47);
		l1.add(87);
		l1.add(32);
		l1.add(45);
		l1.add(98);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		l1.add(23);
		
		
		System.out.println(l1.size());
		System.out.println(l1);
		
		System.out.println("*****************************************");
		List<Integer> li2=new ArrayList<Integer>();
		
		li2.add(1000);
		li2.add(1000);
		
		Integer a=120;
		Integer b=120;
		
		System.out.println(a==b);
		System.out.println(li2);
		System.out.println(li2.contains(a));
		li2.remove(a);
		System.out.println(li2);
		
		  List<Integer> list =
		            new ArrayList<>(Arrays.asList(10, 20, 10, 30));
		  
		  System.out.println(list.remove(1));
		  System.out.println(list);
		  list.add(20);
		  System.out.println(list);
		  
//		  System.out.println(list.remove((list).valueOf(10)));
		
		
		
	}

}
