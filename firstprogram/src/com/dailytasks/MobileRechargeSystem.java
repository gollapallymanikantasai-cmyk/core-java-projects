package com.dailytasks;

import java.util.Scanner;

public class MobileRechargeSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your recharge amount from below : ");
		System.out.println("1. 199");
		System.out.println("2. 399");
        System.out.println("3. 599");
		int v=sc.nextInt();
		switch(v) {
		case 199->System.out.println("28 days,1.5gb/day,unlimited calls");
		case 399->System.out.println("56 days,1.5gb/day,unlimited calls");
		case 599->System.out.println("84 days,2.4gb/day,unlimited calls");
		default ->System.out.println("invalid recharge amount");


		}

	}

}
