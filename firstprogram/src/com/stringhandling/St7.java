package com.stringhandling;

import java.util.Arrays;
import java.util.Scanner;

public class St7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your first word: ");
		String s=sc.next();
		System.out.println("enter your second word: ");
		String ss=sc.next();
		if(s.length()!=s.length()) {
			System.out.println("not an anagram");
		}else {
		char[] c=s.toCharArray();
		char[] cc=ss.toCharArray();
		Arrays.sort(c);
		Arrays.sort(cc);
		if(Arrays.equals(c, cc)) {
			System.out.println("anagram");
		}else {
			System.out.println("not anagram");

		}
		
		}
	}

}
