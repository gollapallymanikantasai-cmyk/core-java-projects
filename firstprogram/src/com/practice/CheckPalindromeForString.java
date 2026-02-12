package com.practice;

import java.util.Scanner;

public class CheckPalindromeForString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String n = sc.next();
		String rev = "";
		int l = n.length();
		for (int i = l - 1; i >= 0; i--) {
			rev += n.charAt(i);
		}
		if (n.equals(rev)) {
			System.out.println("palindrome");
		} else {
			System.out.println("not palindrome");
		}

	}

}
