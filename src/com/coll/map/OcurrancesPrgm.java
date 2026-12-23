package com.coll.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class OcurrancesPrgm {

	public static void main(String[] args) {

		String str = "madhusudan";

		char[] arr = str.toCharArray();

		Map<Character, Integer> map = new HashMap<>();
		
		for (char c : arr) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}

		}

		for (Entry<Character, Integer> c : map.entrySet()) {
			System.out.println(c);
		}

	}

}
