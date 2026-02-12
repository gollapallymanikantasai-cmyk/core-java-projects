package com.langmethods;
import java.util.Scanner;


public class Task2 {
	
	int a=10;
	
	String getName() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name : ");
		String name=sc.next();
		return name;
	}
	
	int sem1() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your sem1 marks: ");
		int marks=sc.nextInt();
		return marks;
	}
	int sem2() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your sem2 marks: ");
		int marks=sc.nextInt();
		return marks;
	}
	int sem3() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your sem3 marks: ");
		int marks=sc.nextInt();
		return marks;
	}
	int sem4() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your sem4 marks: ");
		int marks=sc.nextInt();
		return marks;
	}
	
	char gender() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Gender: ");
		char gender=sc.next().charAt(0);
		return gender;
	}
	

	public static void main(String[] args) {
		
		Task2 t=new Task2();
	    String name=t.getName();
		char gender =t.gender();
		int sem1=t.sem1();
		int sem2=t.sem2();
		int sem3=t.sem3();
		int sem4=t.sem4();
		System.out.println(name);
		System.out.println(gender);
		System.out.println(sem1+sem2+sem3+sem4);
		
	}

}
