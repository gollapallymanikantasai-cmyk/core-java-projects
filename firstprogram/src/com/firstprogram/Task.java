package com.firstprogram;

public class Task {
	
	// instance variable
	int studentId;
	String name;
	
	static int collegeId;
	static String collegeName;
	
	
	//static method
	void mani() {
		System.out.println("mani method idhiii");
	}

	public static void main(String[] args) {
		
		collegeId=10;
		collegeName="Bharath institute of higher education and research";
		
		Task t = new Task();
		t.studentId=21;
		t.name="manikantasai";
		
		System.out.println("country ID : " + collegeId);
		System.out.println("countryName : " + collegeName);
		System.out.println("studentId : " + t.studentId);
		System.out.println("name : " + t.name);
		
		collegeId=11;
		collegeName="vcube";
		
		System.out.println("country ID : " + collegeId);
		System.out.println("countryName : " + collegeName);
		System.out.println("studentId : " + t.studentId);
		System.out.println("name : " + t.name);
		
		t.mani();
		
		
		
		
		
		

	}

}
