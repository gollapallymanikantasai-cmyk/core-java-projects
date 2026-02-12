package com.stringhandling;

import java.util.Scanner;

public class NumToString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		for(int i=0;i<s.length();i++) {
			if(Character.isDigit(s.charAt(i))) {
				String s1=s.charAt(i)+"";
				int num=Integer.parseInt(s1);
				for(int j=0;j<num;j++) {
					System.out.print(s.charAt(i-1));
				}
			}
		}
	}

}
