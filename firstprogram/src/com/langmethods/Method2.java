package com.langmethods;

import java.util.Scanner;

public class Method2 {
	
	// method without return type + with argument
	
	static Scanner sc =new Scanner(System.in);
	static String name;
	static int age;
	static long phone;

	
	void getname(String name) {
        System.out.println("enter name: ");
		System.out.println("student name: "+name);

	}
	
	void getage(int age) {
		System.out.println("Age: "+age);
	}
	
	void getmobile(long mobile) {
		System.out.println("mobile: "+mobile);
	}

	public static void main(String[] args) {
		
		Method2 m = new Method2();
		m.getname(sc.next());
		m.getage(sc.nextInt());
		m.getmobile(sc.nextLong());
		

	}

}
