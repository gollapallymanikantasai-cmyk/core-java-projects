package com.stringhandling;

import java.util.Scanner;

public interface Task6 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s= sc.next();
		String s1=sc.next();
		for(int i=0;i<s.length();i++) {
			boolean status=false;
			for(int j=0;j<s1.length();j++) {
				if(s.charAt(i)==s1.charAt(j)) {
					System.out.print(s.charAt(i));
					break;
				}
			}
			
		}

		
	}

}
