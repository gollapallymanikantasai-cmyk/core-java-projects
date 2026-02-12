package com.constructors;

public class Exam1 {

	int id;
    String name;
    double price;
    
    Exam1(){
//    	Exam e=new Exam();
//    	System.out.println(e);   
    }
    Exam1(int id,String name){
    	this(id,name,100.0);
    	this.id=id;
    	this.name=name;
    	System.out.println("two arg");
    }
    
    Exam1(int id,String name,double price){
    	this.id=id;
    	this.name=name;
    	this.price=price;
    	System.out.println("three arg");
    	
    }

	public static void main(String[] args) {
		
		Exam1 e=new Exam1();
		e.display();

	}
	
	void display() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		System.out.println("price: "+price);
	}

}
