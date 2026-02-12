package com.collectionss;

public class Bike {
	
	int bid;
	String name;
	String model;
	public Bike(int bid, String name, String model) {
		super();
		this.bid = bid;
		this.name = name;
		this.model = model;
	}
	@Override
	public String toString() {
		return "Bike [bid=" + bid + ", name=" + name + ", model=" + model + "]";
	}
	

}
