package practice.library.management;

import java.util.ArrayList;

public class Library {
	
	ArrayList<Book> books = new ArrayList<>();
	
	public void addBook(Book b) {
		books.add(b);
		
		System.out.println(b.title + " Added Successfully.");
	}
	
	public void searchByTitle(String title) {
		
		boolean found = false;
		
		for(Book b: books) {
			
			if(b.title.equalsIgnoreCase(title)) {
				System.out.println("Book Found");
				System.out.println("Title: " + b.title);
				System.out.println("Author: " + b.author);
				System.out.println("ISBN: " + b.isbn);
				System.out.println("Available: " + b.isAvailable);
				
				found = true;
			}
		}
		
		if(!found) {
			System.out.println("Book not found.");
		}
	}
	
	public void borrowBook(String title, Member m) {
		
		for(Book b: books) {
			
			if(b.title.equalsIgnoreCase(title) && b.isAvailable) {
				
				b.isAvailable = false;
				
				m.borrowBooks.add(b);
				
				System.out.println(m.name + " borrowed " + b.title);
				
				return;
				
			}
		}
		
		System.out.println("Book not available.");
	}
	
	public void returnBook(String title, Member m) {
		
		for(Book b: m.borrowBooks) {
			
			if(b.title.equalsIgnoreCase(title)) {
				
				b.isAvailable = true;
				
				System.out.println(m.name + " returned " + b.title);
				
				return;
				
			}
		}
		
		System.out.println("This member did not borrow this book.");
	}
	
	public void showBooks() {
		System.out.println("\n     LIBRARY BOOKS    ");
		
		for(Book b: books) {
			System.out.println("Title: " + b.title + "| Author: " + b.author + "| Available: " + b.isAvailable);
		}
	}

}



























