package com.dailytasks;

import java.util.Scanner;

public class Ternary02 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int marks=sc.nextInt();
		String r=(marks>=90)?"A":(marks>=80?"B":(marks>=60?"C":"FAIL"));
		System.out.println(r);

	}

}
