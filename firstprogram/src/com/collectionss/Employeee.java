
package com.collectionss;

public class Employeee {
	int id;
	String name;
	double sal;
	public Employeee(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Employeee [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	

}
