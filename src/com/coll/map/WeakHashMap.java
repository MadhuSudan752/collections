package com.coll.map;

import java.util.HashMap;
import java.util.Map;

public class WeakHashMap {

	public static void main(String[] args) {
		Map<Object,String> map = new HashMap<>();
		
		map.put(101,"madhu"); 
	
		Student s = new Student();
		map.put(s,"Madhusudan");
		
		map.put("Madhu", "sudan");
		System.out.println(map);
	
		
	}

}

class Student{
	
}
