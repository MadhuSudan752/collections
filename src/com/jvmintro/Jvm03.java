package com.jvmintro;

public class Jvm03 {
	int number;
	String name;
	static int id = 10;
	static String ename = "sudan";

	public static void main(String[] args) {

		Jvm03 jvm = new Jvm03();
		System.out.println(jvm);
		long l = 0x4517d9a3;
		System.out.println(l);
		System.out.println(jvm.hashCode());

		System.out.println(jvm.number);
		System.out.println(jvm.name);

		jvm.number = 343;
		jvm.name = "Madhu";

		System.out.println(jvm.number);
		System.out.println(jvm.name);
		System.out.println();

		System.out.println(id);
		System.out.println(ename);

		jvm.id = 123;
		jvm.ename = "mm";//static variable can change
		System.out.println("*********************");

		System.out.println(id);
		System.out.println(ename);

		Jvm03 jvm2 = new Jvm03();

		System.out.println(jvm2.id);
		System.out.println(jvm2.ename);

	}

}
