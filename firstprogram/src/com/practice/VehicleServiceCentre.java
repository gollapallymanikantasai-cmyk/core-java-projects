package com.practice;

import java.util.Scanner;

public class VehicleServiceCentre {

	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number 1 for two wheeler and 2 for 4 wheeler");
		int n=sc.nextInt();
		switch(n) {
		case 1->{
			System.out.println("two wheeler");
			System.out.println("enter 1 for wash,2 for oil change,3 for full service");
			int n1=sc.nextInt();
			switch(n1) {
			case 1->System.out.println("your vehicle is ready to wash");
			case 2->System.out.println("your vehicle is ready to oil change");
			case 3->System.out.println("your vehicle is ready to full service");
			default->System.out.println("invalid number please enter a valid number");
			}
			
		}
		case 2->{
			System.out.println("four wheeler");
			System.out.println("enter 1 for wash, 2 for engine service, tyre change");
			int n2=sc.nextInt();
			switch(n2) {
			case 1->System.out.println("your vehicle is ready to wash");
			case 2->System.out.println("your vehicle is ready to engine service");
			case 3->System.out.println("your vehicle is ready for tyre change");
			default->System.out.println("invalid number");
			}
		}
		default->System.out.println("invalid number");
		}

	}

}
