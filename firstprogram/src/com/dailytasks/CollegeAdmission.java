package com.dailytasks;

public class CollegeAdmission {
	String name;
	int age;

	CollegeAdmission() {
		System.out.println("constructor called");
		 name="manikantasai";
		 age = 22;
		

		

	}

	void Display() {
		System.out.println(name);
		System.out.println(age);

	}

	public static void main(String[] args) {
		
		CollegeAdmission ca=new CollegeAdmission();

		ca.Display();


	}

}
