package com.constructors;

public class Movie {
	String name;
	String hero;
	String heroine;
	String director;
	double budget;
	
	Movie(String name){
		this.name=name;
		
	}
	Movie(Movie m,String director,double budget){
		this.name=m.name;
		this.hero=m.hero;
		this.heroine=m.heroine;
		this.director=director;
		this.budget=budget;
	}
	Movie(Movie m,String hero,String heroine){
		this.name=m.name;
		this.director=m.director;
		this.hero=hero;
		this.heroine=heroine;
		
	}
	

	public static void main(String[] args) {
		Movie m=new Movie("OG");
		m.show();
		System.out.println("************************");
		Movie m1=new Movie(m,"pawan kalyan","priyanka mohan");
		m1.show();
		System.out.println("************************");
		Movie m2=new Movie(m,"sujith",250000000.00);
		m2.show();

	}
	
	void show() {
		System.out.println("name of the movie: "+ name);
		System.out.println("hero: "+hero);
		System.out.println("heroine: "+heroine);
		System.out.println("director: "+director);
		System.out.println("budget: "+budget);
	}

}
