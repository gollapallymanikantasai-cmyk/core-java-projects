package com.stringhandling;

import java.util.Scanner;

public class Str2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String s2 = "";
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o'
					|| s.charAt(i) == 'u') {
				int c = s.charAt(i) + 1;
				s2 += (char) c;
			} else {
				s2 += s.charAt(i);
			}
		}
		System.out.println(s);

	}

}
