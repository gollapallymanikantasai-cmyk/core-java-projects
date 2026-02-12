package com.casestudy;

public class School {
	int stdId;
	String name;
	char section;
	
	School(int stdId,String name,char section){
		this.stdId=stdId;
		this.name=name;
		this.section=section;
	}
	School(School s){
		this.stdId=s.stdId;
		this.name=s.name;
		this.section=s.section;
	}

	public static void main(String[] args) {
		School s= new School(1,"mani",'A');
		
		School s1=new School(s);
		s.section='b';
		s.show();
		s1.show();

	}
	
	void show() {
		System.out.println("student id: "+stdId);
		System.out.println("name: "+name);
		System.out.println("section: "+section);
	}

}
