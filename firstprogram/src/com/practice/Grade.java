package com.practice;

import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int marks=sc.nextInt();
		if(marks>=0 && marks<=100) {
			if(marks>=35) {
				System.out.println("passsed");
				if(marks>=90) {
					System.out.println("A");
				}
			}else {
				System.out.println("fail");
			}
		}else {
			System.out.println("invalid marks");
		}

	}

}
