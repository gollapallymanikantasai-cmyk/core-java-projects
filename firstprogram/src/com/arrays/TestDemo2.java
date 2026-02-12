package com.arrays;

import java.util.Scanner;

public class TestDemo2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter your size: ");
		int size = sc.nextInt();
		String[] n = new String[size];
		for (int i = 0; i < n.length; i++) {
			
			System.out.println("enter your names: ");
			n[i]=sc.next();

		}
		
		for(int j=0;j<n.length;j++) {
			n[j].toLowerCase().startsWith("m");
			
			System.out.print(n[j].toUpperCase().endsWith("n"));
			System.out.print(n[j].toLowerCase().contains("a"));
		}

	}

}
