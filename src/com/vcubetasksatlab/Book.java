package com.vcubetasksatlab;

public class Book {
	int bookId;
	String title;
	String author;

	Book() {

	}

	Book(int bookId, String title, String author) {
		super();
		this.bookId = bookId;
		this.title = title;
		this.author = author;
	}

	Book(int bookId, String title, Book b) {

		this(bookId, title, b.author);
	}

	public static void main(String[] args) {
		Book book = new Book(1234, "Rawfacts", "sasa");
		book.display();

		Book book1 = new Book(9866, "showfacts", book);
		book1.display();

	}

	void display() {
		System.out.println("************************************");
		System.out.println("Book Id is : " + bookId);
		System.out.println("Book Title is : " + title);
		System.out.println("Author of book : " + author);
	}

}
