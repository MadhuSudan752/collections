package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayList02 {
	public static void main(String[] args) {
		
		
		List<Integer> al = new CopyOnWriteArrayList<>();

		al.add(30);
		al.add(40);
		al.add(50);
		al.add(60);
		al.add(70);
		al.add(80);
		al.add(90);
		al.add(100);
		al.add(110);
		al.add(120);
		
		
		System.out.println("**********************************");
		
		System.out.println(al.size());
		
		Iterator<Integer> ite=al.iterator();
		
		
		while(ite.hasNext()) {//iterating by old object
			System.out.println(ite.next());
			
			al.add(400);//fail safe// and add 400 to new array
			
		}
		
		System.out.println(al);//new array print
		System.out.println(al.size());
		
		
		
		
		
		//use for loop on arraylist
		
		System.out.println("*********************************");
		
		ArrayList<Integer> al2=new ArrayList<>();
		ArrayList<Integer> al3=new ArrayList<>();
		
		
		al2.add(342);
		al2.add(32);
		al2.add(35);
		
		al3.add(43);
		al3.add(342);
		
		al2.retainAll(al3);
		
		System.out.println(al2);
		
		
		System.out.println(al2);
	}
}
