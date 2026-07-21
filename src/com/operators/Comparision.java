package com.operators;

public class Comparision {

	public static void main(String[] args) {
		int a=10;
		float b=20;
		System.out.println(a==b);
		String name=new String("A");
		System.out.println(name.hashCode());
		System.out.println();
		
		String str ="madhu";
		System.out.println(System.identityHashCode(name));
		System.out.println(System.identityHashCode(str));
		System.out.println(System.identityHashCode(name));
		System.out.println(name.hashCode());
	}

}
