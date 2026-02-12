package com.constructors;


public class Parameterized {
	static String model;
	static String brand;
	static String color;
	static double price;

	Parameterized() {
		model = "unknown";
		brand = "unknown";
		color = "unknown";
		price = 0.0;
	}

	Parameterized(String model, String brand, String color, double price) {
		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;

	}
	Parameterized(String model,double price){
		this.model=model;
		this.price=price;
	}

	void display() {
		System.out.println("model name: " + model);
		System.out.println("brand: " + brand);
		System.out.println("color: " + color);
		System.out.println("price: " + price);
	}

	public static void main(String[] args) {
		

		System.out.println("no arg constructors");
		Parameterized pc = new Parameterized();
		pc.display();
		System.out.println("*****************************");
		System.out.println("parameterized constructors");
		Parameterized pc1 = new Parameterized("Xpulse200", "Hero", "whitishblue", 180000);
		pc1.display();
		System.out.println("*****************************");

		Parameterized pc2= new Parameterized("R15","yamaha","monster edition",190000);
		pc2.display();


	}

}
