package com.stringhandling;

import java.util.Scanner;

public class MaximumOccurances {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int max=0;
		char word=' ';
		for(int i=0;i<s.length();i++) {
			int count=0;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
				}
			}
			if(count>max) {
				max=count;
				word=s.charAt(i);
			}
			if(s.charAt(i)<word) {
				word=s.charAt(i);
			}

		}
		System.out.println("Maximum Occurance is "+word);

	}

}
