package com.stringhandling;

import java.util.Arrays;
import java.util.Scanner;

public class St11 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a name:");
		String s=sc.next();
		System.out.println("enter a name:");
		String ss=sc.next();
		
		if(s.length()==ss.length()) {
		char[] c=s.toCharArray();
		char[] cc=ss.toCharArray();
		Arrays.sort(c);
		Arrays.sort(cc);
		if(Arrays.equals(c, cc)) {
			System.out.println("anagram");
		}else {
			System.out.println("not anagram");
		}

		}else {
			System.out.println("not anagram");
		}
	}
}
