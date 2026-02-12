package com.allproblems;

import java.util.Scanner;

public class DuckNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean status = false;
		for (int i = n; i > 0; i /= 10) {
			int rem = i% 10;
			if (rem == 0) {
				status = true;
			}
		}
		if(status) {
			System.out.println("duck");
		}else {
			System.out.println("not a duck");
		}

	}

}
