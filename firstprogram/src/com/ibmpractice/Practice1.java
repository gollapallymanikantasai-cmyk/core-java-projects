package com.ibmpractice;

import java.util.Scanner;

public class Practice1 {
//	Two-Sum (Pair Sum)
	public static void main(String[] args) {
		int[] a = { 2, 7, 11, 5 };
		Scanner sc = new Scanner(System.in);
		int target = sc.nextInt();
		boolean status=false;
		int c=0;
		int c1=0;
		for (int i = 0; i < a.length; i++) {
			if(a[i]==target) {
				System.out.println(a[i]);
				break;
			}

			for (int j = i + 1; j < a.length; j++) {
			
				if (a[i] + a[j] == target) {
					status=true;
					c=a[i];
					c1=a[j];
					break;
				}
				
			}

		}
		if(status) {
			System.out.println(c+" + "+c1+" = "+target);
		}else {
			System.out.println("there is no combination ");
		}
	}

}
