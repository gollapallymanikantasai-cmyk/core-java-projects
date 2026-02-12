package com.shallowcopy;

class Employeee{
	int id;
	Addresss add;
	public Employeee(int id, Addresss add) {
		this.id = id;
		this.add = add;
	}
	
	Employeee(Employeee e){
		this.id=e.id;
		this.add=new Addresss(e.add.city);
	}
	
}

class Addresss{
	String city;

	public Addresss(String city) {
		this.city = city;
	}
	
}

public class DeepCopy {

	public static void main(String[] args) {
		
		Addresss a=new Addresss("hanamkonda");
		Employeee e=new Employeee(1,a);
		Employeee e1=new Employeee(e);
		System.out.println(e.id);
		System.out.println(e1.id);
		System.out.println(e.add.city);
		System.out.println(e1.add.city);
		e.add.city="hude";
		System.out.println(e.add.city);
		System.out.println(e1.add.city);
		

	}

}
