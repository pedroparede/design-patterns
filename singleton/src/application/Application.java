package application;

import entities.Library;

public class Application {

	public static void main(String[] args) {
		String book1 = "Effective Java";
		String book2 = "Java How To Program";
		
		Library library = Library.getInstance();
		library.insertBook(book1);
		library.insertBook(book2);
		
		Library library2 = Library.getInstance();
		
		System.out.println("Books on the shelf: ");
		System.out.println(library2.getBooks());
		System.out.println();
		
		library.removeBook(book2);
		System.out.println("Books on the shelf: ");
		System.out.println(library2.getBooks());
	}

}
