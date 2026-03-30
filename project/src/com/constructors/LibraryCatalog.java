package com.constructors;

class Book {
	//String title;
	//String author;
	Book(String title,String author){
		//this.title=title;
		//this.author=author;
		System.out.println("Book Constructor");
		System.out.println("Title:"+title);
		System.out.println("Author:"+author);

	}
	
}

class Reference_books extends Book{
	//String edition;
	Reference_books(String title,String author,String edition){
		super(title,author);
		//this.edition=edition;
		System.out.println("Reference Books Costructor");
	}
	
}

class Ebooks extends Book{
	//String downloadlink;
	Ebooks(String title,String author,String downloadlink){
		super(title,author);
		//this.downloadlink=downloadlink;
		System.out.println("EBooks Costructor");
	}
	
}

public class LibraryCatalog {
	
	public static void main(String[] args) {
		Reference_books rb=new Reference_books("Java Handbook","James Gosling","3rd edition");
		Ebooks eb=new Ebooks("Effective Java","Joshua Bloch","www.download.com/ejava");

	}

}


