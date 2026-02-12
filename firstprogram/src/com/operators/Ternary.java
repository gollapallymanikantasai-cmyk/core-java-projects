package com.operators;

import java.util.Scanner;

// ternary operator
public class Ternary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a value : ");
		int a = sc.nextInt();
		System.out.println(" enter b value : ");
		int b = sc.nextInt();
		System.out.println(" enter c value : ");
		int c = sc.nextInt();
		int max=(a>b?a:(b>c?b:(c>a?c:a)));
		System.out.println("maximum number: "+max);

	}

}
