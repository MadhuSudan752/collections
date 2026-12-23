package com.exceptionhandlingtasks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable{
	String name = "Madhu";
	transient String password = "madhu123";
	int age = 23;
	transient long bal=20274373;
}

public class DrivenClass1 {

	public static void main(String[] args) throws IOException {
		
		System.out.println("Main method started");

		File file = new File("D:\\forJavaPurpose\\vcube\\madhu123.txt");
		Student student = new Student();

		FileOutputStream fos = new FileOutputStream(file);

		ObjectOutputStream oos = new ObjectOutputStream(fos);

		oos.writeObject(student);
		
		System.out.println("Main method ended");

	}

}
