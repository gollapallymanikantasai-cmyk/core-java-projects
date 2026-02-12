package com.switchcase;

import java.util.Scanner;
//Using nested switch, write a program that accepts day (1-7) and 
//time (Morning, Evening) and prints a schedule.

public class Test02 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter days 1-7: ");
		int day=sc.nextInt();
		System.out.println("enter morning or evening:");
		String time=sc.next();
		switch(day) {
		case 1,2,3,4,5,6,7->{
			switch(time) {
			case "morning"->System.out.println("day: "+day+" morning");
			case "evening"->System.out.println("day"+day+" evening");
			default->System.out.println("unknown");
			}
		}
		default->System.out.println("unknown");
		}
		sc.close();

	}

}
