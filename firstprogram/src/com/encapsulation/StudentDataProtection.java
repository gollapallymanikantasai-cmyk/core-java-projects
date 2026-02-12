package com.encapsulation;

public class StudentDataProtection {
	private int sid=2;
	private String sname="ajith";
	private char grade;
	
	void setSid(int sid) {
		this.sid=sid;
	}
	int getSid() {
		return sid;
	}
	
	void setSname(String sname) {
		this.sname=sname;
	}
	String getSname() {
		return sname;
	}

	public static void main(String[] args) {
		StudentDataProtection s=new StudentDataProtection();
		s.setSid(1);
		s.setSname("mani");
		System.out.println(s.getSid());
		System.out.println(s.getSname());
	}

}
