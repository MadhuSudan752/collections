package com.javafndmtls;

import java.math.BigDecimal;
import java.math.BigInteger;

class Dog {// user defined data types
	Dog address;
}

class Student {
	
	Student student;
	Dog address;
	
	int ch='e';

}

public class DataTypesObjectDT03 {
	// cntl+o show the constructors
	// Object Data types

	// pre-defined object data types
	// Store in scp
	String s = "Madhusudan";// String literals >>>>>constant value
	String str = new String("java");// String object>>>>>>>heap area
	// only String can store " "(double quots)
	StringBuffer s1 = new StringBuffer("Madhu");
	StringBuilder s2;

	BigInteger i = new BigInteger("642543575386864856836566536569735963536");
	BigDecimal i2;
	BigInteger i6 = new BigInteger("642543575386864856836566536569735963536");

	// pre-define methods have

	// Wrapper object data types

	Integer i3 = 100;// auto boxing : coverting primitive to wrapper object from 1.5
	Integer i9 = new Integer(123);// depricated

	Integer ii = Integer.valueOf(199); // internal using value of method()

	Character ch;
	Float f1;
	Double d1;
	Short sh;
	Byte b1;
	Long l1;
	
	//caching:  127 store only same object not creating new object
	//more than 127 it create a new object
	//== checks addresses of the object
	

	int i10 = i3;// auto unboxing wrapper object to primitive
	int inte = i3.intValue();// internal value
	// user defined data types
	Student student;
	Dog dog;

	public static void main(String[] args) {

		DataTypesObjectDT03 d3 = new DataTypesObjectDT03();

		System.out.println(d3.s);
		System.out.println(d3.str);
		System.out.println(d3.s1);
		System.out.println(d3.s2);

		System.out.println(d3.i);
//		System.out.println(d3.i+d3.i6);//+ operator not suitable for biginteger
		System.out.println("multiply big integer" + d3.i.multiply(d3.i6));
		System.out.println(d3.i2);

		System.out.println(d3.i3);
		System.out.println(d3.ch);
		System.out.println(d3.f1);
		System.out.println(d3.d1);
		
		Student stt = new Student();

		System.out.println(stt.ch);
		System.out.println(d3.dog);

	}

}
