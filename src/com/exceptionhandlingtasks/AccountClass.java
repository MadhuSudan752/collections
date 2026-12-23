package com.exceptionhandlingtasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountClass {
	String name;

	public static void main(String[] args) throws ExistNameAlready {

		System.out.println("Main methos started");
		List<String> li = new ArrayList<String>();
		// Default Names in Account
		li.add("madhu");
		li.add("sudan");
		li.add("buddi");
		AccountClass ac = new AccountClass();

		try(Scanner sc = new Scanner(System.in)) {

			System.out.println("Enter the name for creating account");

			ac.name = sc.next();

			if (!li.contains(ac.name)) {
				System.out.println("Name is not Exist in our account");
				System.out.println("Acount create successfully !!!!!");
				System.out.println("Thankyou");
			} else {
				throw new ExistNameAlready("Name is already exist in our records");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Main method ended");

	}

}
