package com.stringhandling;

import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = "simple3 java1 is2";
		String[] s1 = s.split(" ");
		String s3 = "";
		int n = 1;
		for (String r : s1) {
			for (String word : s1) {
				if (word.contains(n + "")) {
					s3 += word.replace(n + "", " ");
					n++;
				}
			}
		}
		System.out.println(s3);

	}

}
