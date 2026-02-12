package com.constructors;

public class Vehiclee {
	
	String type;
	
	Vehiclee(String type){
		this.type =type;	
	}

	public static void main(String[] args) {

	}
	

}

class Car extends Vehiclee{
	String brand;
	Car(String type,String brand){
		super(type);
		this.brand=brand;	
	}
	public static void main(String[] args) {
		
	}
	void show() {
		System.out.println("type: "+type);
		System.out.println("brand: "+brand);
	}
}

class ElectricVehicle extends Car{
	double capacity;
	ElectricVehicle(String type,String brand,double capacity){
		super(type,brand);
		this.capacity=capacity;
	}
	public static void main(String[] args) {
		ElectricVehicle ev =new ElectricVehicle("petrol","maruthi suzuki",40);
		ev.show();
		System.out.println("********************");
		Car c=new Car("diesel","volkswagen");
		c.show();
	}
	void show() {
		System.out.println("type: "+type);
		System.out.println("brand: "+brand);
		System.out.println("capacity: "+capacity);
	}
}
