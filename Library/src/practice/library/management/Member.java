package practice.library.management;

import java.util.ArrayList;

public class Member {
	
	String name;
	
	ArrayList<Book> borrowBooks = new ArrayList<>();
	
	public Member(String _name) {
		this.name = _name;
	}

}
