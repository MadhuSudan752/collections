package com.exceptionhandlingtasks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DrivenClass2 {

	public static void main(String[] args) throws IOException,ClassNotFoundException{
		System.out.println("Main method started");
		
		File file = new File("D:\\forJavaPurpose\\vcube\\madhu123.txt");
		
		FileInputStream fis = new FileInputStream(file);
		ObjectInputStream ois= new ObjectInputStream(fis);
		
		Student s= (Student)ois.readObject();
		
		System.out.println(s.name);
		System.out.println(s.password);
		System.out.println(s.age);
		System.out.println(s.bal);
		
		fis.close();	
		
		
		System.out.println("Main method ended");

	}

}
