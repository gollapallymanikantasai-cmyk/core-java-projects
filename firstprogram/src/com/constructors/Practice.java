package com.constructors;

import java.util.Scanner;

public class Practice {
	
	String name;
	String brand;
	String color;
	double price;
	
	Practice(){
		
		name="unknown";
		brand="unknown";
		color="unknown";
	}
	
	Practice(String name,double price){
		this(name,"hero","whitishblue",price);
		this.name=name;
		this.price=price;
		
	}
	Practice(String name,String brand,String color,double price){
		this.name=name;
		this.brand=brand;
		this.color=color;
		this.price=price;
	}
	
	

	public static void main(String[] args) {
		
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		
		Practice p=new Practice("xpulse",1800000);
		p.display();
		System.out.println("enter name: ");
		p.name=sc.next();
		Practice p1=new Practice(p.name,100000);
		p1.display();
		
		
	

	}
	
	void display() {
		System.out.println("name: "+name);
		System.out.println("brand: "+brand);
		System.out.println("color: "+color);
		System.out.println("price: "+price);
	}

}
