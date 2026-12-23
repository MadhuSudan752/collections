package com.collections;

import java.util.Stack;

public class Stack01 {

	public static void main(String[] args) {
		
		Stack<String> st1=new Stack<>();
		
		st1.push("Madhu");
		st1.push("Sudan");
		st1.push("Bandari");
		st1.push("Bms");
		st1.push("Bandari madhusudan");
		
		
//		st1.peek();
		
		System.out.println(st1.pop());
		System.out.println(st1.peek());
		
		System.out.println(st1.search("Bandari madhusudan"));
		System.out.println(st1.search("Madhu"));
		
		
		
	}

}
