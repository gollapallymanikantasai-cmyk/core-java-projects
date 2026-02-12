package com.stringhandling;

import java.util.Scanner;

public class WithoutDuplicates {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		boolean[] b=new boolean[s.length()];
		for(int i=0;i<s.length();i++) {
			boolean status=false;
			for(int j=0;j<s.length();j++) {
				if(i!=j&&s.charAt(i)==s.charAt(j)) {
					status=true;
				}
			}
			if(!status) {
				System.out.print(s.charAt(i));
			}
			
		}

	}

}
