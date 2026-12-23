package com.jvmintro;

public class Jvm4 {

	   static Jvm4 jvm4 = new Jvm4();
	
	static int eid;
	static String ename;

	int id;
	String name;

	static {
		System.out.println("Static block 1");
//		Jvm4 jvm42 = new Jvm4();
	}

	{
		System.out.println("Insatnce block");
		Jvm4 jvm42= new Jvm4();
	}
	{
		System.out.println("Another Instance block");
	}

	public static void main(String[] args) {

		System.out.println(eid);

//		Jvm4 jvm4 = new Jvm4();

		System.out.println(eid);

//		Jvm4 jvm2 = null;

//		System.out.println(jvm2.eid);
//		System.out.println(jvm2.id);//NPE

		System.out.println("******************");

	}

}
