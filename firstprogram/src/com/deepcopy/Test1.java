package com.deepcopy;

class Library{
	Book b;
	Library(Book b){
		this.b=b;
	}
	Library(Library l){
		this.b=new Book(l.b.title,l.b.author);
	}
}
class Book{
	String title;
	String author;
	
	Book(String title,String author){
		this.title=title;
		this.author=author;
	}
}

public class Test1 {

	public static void main(String[] args) {
		
		Book b=new Book("manikanta","ajth");
		Library l=new Library(b);
		Library l1=new Library(l);
		System.out.println(l.b.author);
		System.out.println(l1.b.author);
		l.b.author="praveen";
		System.out.println(l.b.author);
		System.out.println(l1.b.author);
		

	}

}
