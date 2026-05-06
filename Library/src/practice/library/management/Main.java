package practice.library.management;

public class Main {

	public static void main(String[] args) {
		
		Library lib = new Library();

        // books
        Book b1 = new Book("Java", "James Gosling", "101");
        Book b2 = new Book("Python", "Guido", "102");
        Book b3 = new Book("C++", "Bjarne", "103");

        // add books
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        // member
        Member m1 = new Member("Gaurav");

        // show books
        lib.showBooks();

        // search
        System.out.println("\nSearching Book...");
        lib.searchByTitle("Java");

        // borrow
        System.out.println("\nBorrowing Book...");
        lib.borrowBook("Java", m1);

        // show books after borrow
        lib.showBooks();

        // return
        System.out.println("\nReturning Book...");
        lib.returnBook("Java", m1);

        // final list
        lib.showBooks();


	}

}
