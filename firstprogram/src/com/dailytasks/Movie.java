package com.dailytasks;

public class Movie {
	String moviename;
	String hero;
	String heroine;
	String director;
	double budget;
	
	Movie(String director){
	    this.director=director;
	}
	Movie( Movie m,String moviename,double budget){
		this(moviename,budget,"pawankalyan","priyanka mohan");
		this.moviename=moviename;
		this.budget=budget;
		this.director=m.director;
	
	}
	
	
	Movie(Movie m,String hero,String heroine){
		this.hero=hero;
		this.heroine=heroine;
		this.director=m.director;
	}
	
	Movie(String moviename,double budget,String hero,String heroine){
		this.moviename=moviename;
		this.hero=hero;
		this.heroine=heroine;
		this.budget=budget;
		
	}

	public static void main(String[] args) {
		Movie m=new Movie("sujith");
		m.display();
		Movie m1=new Movie(m, "ojas gambheera",25000000);
		m1.display();

	}
	
	void display() {
		System.out.println("moviename: "+moviename);
		System.out.println("hero: "+hero);
		System.out.println("heroine: "+heroine);
		System.out.println("director: "+director);
		System.out.println("budget: "+budget);
	}

}
