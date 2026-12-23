package com.oops.methodoverridingrules;

public class ParentClass{
	
	 void show() throws Throwable {
		System.out.println("Parent show method called");
	}
	 void print() {
		System.out.println("Parent print method called");
	}
	 void display() {
		System.out.println("Parent display method called");
	}
	 
	 String name() {
		 
		 String st="";
		 
		 System.out.println("Parent name Method called");
		 
		 return st;
	 }
	 
	 Number numberMethod() {
		 System.out.println("Parent dbms method called");
		 
		 return 10.0;
	 }
	 
	 int num() {
		 System.out.println("Parent num method called");
		 
		 return 10;
	 }
	 
	 
	 Object objectMethod() {
		 
		 System.out.println("Parent Object method called");
		 
		 return new Object();
	 }
	 
	 private void privateMethod() {
		 System.out.println("Parent private method");
	 }
	 
	 static void staticMethod() {
		 System.out.println("Parent static method");
	 }
	 
	 
	 
	 
	 
	 

}
