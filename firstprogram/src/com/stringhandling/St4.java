package com.stringhandling;

import java.util.Scanner;

public class St4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		int vowels=0;
		int consonants=0;
		String s1=s.toLowerCase();
		for(int i=0;i<s1.length();i++) {
			if(s1.charAt(i)=='a'||s1.charAt(i)=='e'||s1.charAt(i)=='i'||s1.charAt(i)=='o'||s1.charAt(i)=='u') {
				vowels++;
			}else {
				consonants++;
			}
		}
		System.out.println("vowels: "+vowels);
		System.out.println("consonants: "+consonants);

	}

}
