package com.stringhandling;

import java.util.Scanner;

public class St12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String s1 =sc.next();
		char[] c = s.toCharArray();
		char[] cc = s1.toCharArray();
		for (int i = 0; i < c.length; i++) {
			for (int j = 0; j < c.length - 1; j++) {
				if (c[j] > c[j + 1]) {
					int temp = c[j];
					c[j] = c[j + 1];
					c[j + 1] = (char) temp;
				}
				if (cc[j] > cc[j + 1]) {
					int temp = cc[j];
					cc[j] = cc[j + 1];
					cc[j + 1] = (char) temp;
				}

			}
		}
	
		int count = 0;
		for (int i = 0; i < c.length; i++) {
			if (c[i] == cc[i]) {
				count++;
				//System.out.println("anagram");
			}
		}
		if(count == c.length) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not Anagram");
		}
	}
}
