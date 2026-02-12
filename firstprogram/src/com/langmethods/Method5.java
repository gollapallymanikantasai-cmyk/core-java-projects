package com.langmethods;

class Employee{
	int eid;
	String ename;
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", address=" + address + "]";
	}
	Address address;
	
}

class Address{
	String city;
	String street;
	@Override
	public String toString() {
		return "Address [city=" + city + ", street=" + street + "]";
	}
}

public class Method5 {
	static char method() {
		int a =65;
		return (char)a;
	}
	
	static int method1() {
		char c='a';
		return c;
	}
	
	static Employee getdetails(Address add) {
		Employee e=new Employee();
		e.eid=123;
		e.ename="manikantasai";
		return e;
	}
	

	public static void main(String[] args) {
		Address a=new Address();
		Employee emp=getdetails(a);
		System.out.println(emp);

	}

}
