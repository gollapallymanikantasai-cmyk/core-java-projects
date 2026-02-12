package com.dailytasks;

import java.util.Scanner;

class Vehiclee{
	void rent(int hours) {
		
	}
}

class Bike extends Vehiclee{
	void rent(int hours) {
		System.out.println("total rent : "+ hours*100);
	}
}

class Carss extends Vehiclee{
	void rent(int hours) {
		System.out.println("Total rent : "+ hours*500);
	}

}

public class Driver {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter car for 1 and bike for 2: ");
		int n=sc.nextInt();
		switch(n) {
		case 1->{
			System.out.println("how many hours: ");
			
			Carss c=new Carss();
			int h=sc.nextInt();
			c.rent(h);
		}
		case 2->{
			System.out.println("how many hours: ");
			int h=sc.nextInt();
			Bike c=new Bike();
			c.rent(h);
		}
		default->{
			System.out.println("invalid");
		}
		}
		

	}

}
