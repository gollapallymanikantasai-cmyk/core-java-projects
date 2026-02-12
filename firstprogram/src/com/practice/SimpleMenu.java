package com.practice;

import java.util.Scanner;

public class SimpleMenu {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter frst number:");
		double a=sc.nextDouble();
		System.out.println("enter second number: ");
		double b=sc.nextDouble();
		System.out.println("please re enter below to options to perform operations:");
		System.out.println("1.Add");
		System.out.println("2.Subtract");
		System.out.println("3.multiply");
		System.out.println("4.divide");
		System.out.println("re enter options: ");
		String o=sc.next();
		switch(o) {
		case "add"->System.out.println(a+b);
		case "sub"->System.out.println(a-b);
		case "multiply"->System.out.println(a+b);
		case "divide"->System.out.println(a+b);
        default->System.out.println("unknown");
		
		}


	}

}
