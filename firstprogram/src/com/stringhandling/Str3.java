package com.stringhandling;

import java.util.Scanner;

public class Str3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String s1="";
		for(int i=0;i<=s.length();i++) {
			if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u') {
				s1=s.charAt(i)+s1;
			}
		}
		System.out.println(s1);

	}

}
