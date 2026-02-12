package com.arrayspractice;

import java.util.Scanner;

public class TargetSum {

	public static void main(String[] args) {
		int[] a = { 2, 7, 11, 15, 11 };
		Scanner sc = new Scanner(System.in);
		int target = sc.nextInt();
		boolean found=false;
		for (int i = 0; i < a.length; i++) {
			
				for (int j = i+1; j < a.length; j++) {

					if ( a[i] + a[j] == target) {
						System.out.println(a[i] + " + " + a[j] + " = " + target);
						found=true;
					}
				
			}
				if(found) {
					break;
				}
		}
	}
}
