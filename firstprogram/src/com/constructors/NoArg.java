package com.constructors;

import java.util.Scanner;

public class NoArg {
	Scanner sc=new Scanner(System.in);
	String model;
	String brand;
	String color;
	int price;
	
	
	NoArg(){
		model="unknown";
		brand="unknown";
		color="unknown";
		price=0;
		
	}
	
	
	

	public static void main(String[] args) {
		
		NoArg na=new NoArg();
		System.out.println(na.model);
		System.out.println(na.brand);
		System.out.println(na.color);
		System.out.println(na.price);
         
	}

}
