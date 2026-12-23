package com.oops.polymorphism;

public class MethodOverLoa01 {

	public static void main(String[] args) {
		MethodOverLoa01 m = new MethodOverLoa01();
		
		m.addition(10,10);
		
		m.hello("Madhu");
		m.hello(null);
		

	}
//	void addition(int a,int b) {
//		
//	}
//	void addition(int a,float b) {
//		
//	}
	void addition(float a,int b) {
		
	}
	void addition(float a,float b) {
		
	}
	
	 void hello(String name){
		System.out.println("Hello String method");
	}
	 void hello(Object name){
		 System.out.println("Hello Object method");
	 }

}
