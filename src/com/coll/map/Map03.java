package com.coll.map;

import java.util.IdentityHashMap;
import java.util.Map;

public class Map03 {

	public static void main(String[] args) {
		
		String str1="madhu";
		String str2="madhu";
		
		String s1=new String("java");
		String s2=new String("java");
		
		Map<String,String> map = new IdentityHashMap<>();
		
		map.put(s1, "s1");
		map.put(s2, "s2");
		map.put(str1, "str1");//Overriden
		map.put(str2, "str2");
		
		System.out.println(map);
		
		System.out.println(map.get("java"));//null vasthadhi
		System.out.println(map.get(s1));
		System.out.println(map.get(s2));

	}

}
