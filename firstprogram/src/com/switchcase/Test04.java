package com.switchcase;

import java.util.Scanner;

public class Test04 {
//	You are designing a college grading system. First switch checks Department (CSE, ECE, ME).
//	Nested switch checks Year (1, 2, 3, 4) and prints the subjects. Implement it.

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter department: ");
		String dept=sc.next();
		System.out.println("enter year: ");
		int year=sc.nextInt();
		switch(dept) {
		case "CSE"->{
			switch(year) {
			case 1->System.out.println("maths "+"physics "+"chemistry "+"biology");
			case 2->System.out.println("c "+"web development "+"c++");
			case 3->System.out.println("python "+"java "+"internet of things");
			case 4->System.out.println("mini project "+"major project");
			}

		}case "ECE"->{
			switch(year) {
			case 1->System.out.println("maths "+"physics "+"chemistry "+"biology");
			case 2->System.out.println("electronic "+"web development "+"c++");
			case 3->System.out.println("python "+"mic "+"internet of things");
			case 4->System.out.println("mini project "+"major project");
			}
		
		}

		}

	}

}
