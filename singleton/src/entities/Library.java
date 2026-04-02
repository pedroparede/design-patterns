package entities;

import java.util.ArrayList;

public class Library {
	private static Library instance;
	private ArrayList<String> bookshelf = new ArrayList<>();
	
	private Library() {
		
	}
	
	public static Library getInstance() {
		if (instance == null) {
			instance = new Library();
		}
		return instance;
	}
	
	public void insertBook(String book) {
		bookshelf.add(book);
	}
	
	public void removeBook(String book) {
		bookshelf.remove(book);
	}
	
	public String getBooks() {
		return bookshelf.toString();
	}
}
