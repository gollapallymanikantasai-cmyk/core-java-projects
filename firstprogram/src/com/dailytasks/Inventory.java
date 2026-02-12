package com.dailytasks;

public class Inventory {
	int id;
	String name="unknown";
	double price=50.0;
	int quantity=1;
	
	Inventory(){
		this(1,"santoor");
		
	}
	Inventory(int id,String name){
		this.id=id;
		this.name=name;
		
	}
	
	Inventory(int id,String name,double price){
		this(id,name,price,1);
		this.id=id;
		this.name=name;
		this.price=price;
	}
	Inventory(int id,String name,double price,int quantity){
		this.id=id;
		this.name=name;
		this.price=price;
		this.quantity=quantity;
	}

	public static void main(String[] args) {
        Inventory i=new Inventory(2,"santoor",25);
        i.display();
        
	}
	
	void display() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		System.out.println("price: "+price);
		System.out.println("quantity: "+quantity);
	}

}
