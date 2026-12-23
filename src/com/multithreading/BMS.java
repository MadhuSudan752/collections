package com.multithreading;

class BookMyShow {

	int total_tickets = 10;

	synchronized public void tickets(String name, int tickets) {

		if (total_tickets >= tickets) {
			total_tickets -= tickets;
			System.out.println(tickets + "-> booked successfuly : " + name);
			System.out.println("The remaining tickets are : " + total_tickets);

		} else {
			System.out.println("sold out the tickets : " + name);
			System.out.println("The remaining tickets are : " + total_tickets);
		}
	}

}

class Customer extends Thread {
	BookMyShow b;
	String name;
	int tickets;

	public Customer(BookMyShow b, String name, int tickets) {
		this.b = b;
		this.name = name;
		this.tickets = tickets;
	}

	@Override
	public void run() {
		b.tickets(name, tickets);
	}

}

public class BMS {

	public static void main(String[] args) {
		BookMyShow b = new BookMyShow();

		Customer c1 = new Customer(b, "madhu", 4);
		Customer c2 = new Customer(b, "sudan", 4);
		Customer c3 = new Customer(b, "sweety", 4);
		c3.start();
		c2.start();
		c1.start();

	}

}
