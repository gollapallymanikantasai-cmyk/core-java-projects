package com.casestudy;

class Car extends Type{
	
	int seatcapacity;
	
	Car(int seatcapacity){
		super(1234,"ford",2000);
		this.seatcapacity=seatcapacity;
	}
	
	void display() {
		super.display();
		System.out.println(seatcapacity);
	}
	
	public static void main(String[] args) {
		Car c=new Car(4);
		c.display();
		
	}
}
