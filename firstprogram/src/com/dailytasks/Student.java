package com.dailytasks;

public class Student {
	
	int stdid;
	String name;
	String college;
	String branch;
	
	Student(){
		this(1);
		System.out.println("non arg");
	}
	
	Student(int stdid){
		this("Manikantasai","Vcube");
		this.stdid=stdid;
		
	}
	Student(String name,String college){
		this("Ajith","bharath","CSE");
		this.name=name;
		this.college=college;
	}
	Student(String name,String college,String branch){
		this.name=name;
		this.college=college;
		this.branch=branch;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Student s=new Student();
		s.show();
		Student s1=new Student("ajith","bharath","CSE");
		s1.show();

	}
	void show() {
		System.out.println(stdid);
		System.out.println(name);
		System.out.println(college);
		System.out.println(branch);
	}

}
