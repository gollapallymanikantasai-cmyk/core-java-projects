package com.casestudy;

public class Type {
	
	int vehiclenumber;
	String brand;
	double price;
	

	Type(int vehicleNumber, String brand, double pricePerDay) {
		this.vehiclenumber=vehiclenumber;
		this.brand=brand;
		this.price=price;
	}
	
	void display() {
		System.out.println(vehiclenumber);
		System.out.println(brand);
		System.out.println(price);
	}
}


