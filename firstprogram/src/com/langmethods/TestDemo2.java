package com.langmethods;
import java.util.Scanner;

public class TestDemo2 {
	

	public static void main(String[] args) {
		
		TestDemo2 t=new TestDemo2();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name: ");
		String name=sc.next();
		System.out.println("enter your age: ");
		char age=sc.next().charAt(0);
		System.out.println("enter your department: ");
		String dept=sc.next();
		System.out.println("enter your sem 1 marks: ");
		int sem1=sc.nextInt();
		System.out.println("enter your sem 2 marks: ");
		int sem2=sc.nextInt();
		System.out.println("enter your sem 3 marks: ");
		int sem3=sc.nextInt();
		System.out.println("enter your sem 4 marks: ");
		int sem4=sc.nextInt();
		int total_marks=700*4;
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Department: "+dept);
		System.out.println("Total marks : "+ (sem1+sem2+sem3+sem4) + " out of"+total_marks);
		
		
		
	}

}
