package com.shallowcopy;

//Create a Book class with:
//
//String title;
//Author author;  // another class
//
//
//Perform a shallow copy of a Book object and then change the author.name.
//Check what happens to the original Book.
//
//🧠 Goal: Show that nested objects share the same reference.

class Book implements Cloneable{
	String title;
	Author author;
	public Book(String title, Author author) {
		this.title = title;
		this.author = author;
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	
}
class Author{
	String name;

	public Author(String name) {
		this.name = name;
	}
	
}
public class Problem2 {

	public static void main(String[] args) throws CloneNotSupportedException{
		Author author=new Author("mani");
		Book b=new Book("APJ",author);
		Book b1=(Book)b.clone();
		b.author.name="kanta";
		System.out.println(b.title);
		System.out.println(b.author.name);
		System.out.println(b1.author.name);
		

	}

}
