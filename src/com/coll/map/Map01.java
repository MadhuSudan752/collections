package com.coll.map;


import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class Map01 {

	public static void main(String[] args) {
		
		Map<Integer,String> map = new HashMap<>();
		
		Map map2 = new TreeMap<>();
		map2.put(101, "ha");
		map2.put(102, 103);
//		System.out.println(map2);
		
		map.put(101, "Madhusudan");
		map.put(102, "Ramesh");
		map.put(103, "Suresh");
		map.put(104, "Mahesh");
		map.put(105, "Rajesh");
		map.put(106, "Kiran");
		map.put(107, "Arjun");
		map.put(108, "Praveen");
		map.put(109, "Sai");
		map.put(110, "Vamsi");
		
//		System.out.println(map);
//		
//		
//		System.out.println(map.containsKey(101));
//		System.out.println(map.containsValue("Sai"));
//		
		System.out.println(map.get(101));
//		System.out.println(map.put(101, "Buddi"));
//		System.out.println(map.put(111, "Bajji"));
//		
//		System.out.println(map);
		
		System.out.println(map.keySet());
		System.out.println(map.values());
		
		
		Set<Entry<Integer,String>> entries = map.entrySet();
		
		for (Entry<Integer, String> entry : entries) {
			System.out.println(entry.getKey()+" -> "+entry.getValue());
		}
		
		
	}

}
