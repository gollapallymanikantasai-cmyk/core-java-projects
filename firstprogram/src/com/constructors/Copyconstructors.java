package com.constructors;

public class Copyconstructors {
	
	String movieName;
	String hero;
	String heroine;
	double budget;
	
	Copyconstructors(){
		this("ojas Ghambeera","pawan kalyan","priyanka",25000000);
	}
	Copyconstructors(String movieName,String hero,String heroine,double budget){
		this.movieName=movieName;
		this.hero=hero;
		this.heroine=heroine;
		this.budget=budget;
	}
	Copyconstructors(Copyconstructors c1){
		this.movieName=c1.movieName;
		this.budget=c1.budget;
		
	}


	public static void main(String[] args) {
		
		Copyconstructors c1=new Copyconstructors("spirit","prabhas","tripti dimri",500000000);
		c1.show();
		Copyconstructors c=new Copyconstructors(c1);
		c.show();
		

	}
	
	void show() {
		System.out.println("movie name: "+movieName);
		System.out.println("hero: "+hero);
		System.out.println("heroine: "+heroine);
		System.out.println("budget: "+budget);
	}

}
