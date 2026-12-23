package com.oops.methodoverridingrules;

import java.io.IOException;

public class ChildClass2 extends ParentClass {

	public static void main(String[] args) {
		
		ChildClass2 ch2=new ChildClass2();
		
		
	}
	
	void ch2Method() throws Throwable{
		System.out.println("hdhd");
	}
	
	void show() throws IOException {
		System.out.println("Ch 2 show method called");
		
	}

}
