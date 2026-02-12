package com.encapsulation;

//encapsulation= data hiding+ abstraction
public class Employee {
	static private int eid;
	private String ename;
	private long phone;
	private double salary;
	
	void setEid(int eid) {
		this.eid=eid;
	}
	int getEid() {
		return eid;
	}
	void setEname(String ename) {
		this.ename=ename;
	}
	String getEname() {
		return ename;
	}
	void setPhone(long phone) {
		this.phone=phone;
	}
	long getPhone() {
		return phone;
	}
	
}
