package practice.library.management;

public class Book {
	
	String title;
	String author;
	String isbn;
	boolean isAvailable;
	
	public Book(String _title, String _author, String _isbn)
	{
		this.title = _title;
		this.author = _author;
		this.isbn = _isbn;
		this.isAvailable = true; //because book initially available rahegi
		
	}

}
