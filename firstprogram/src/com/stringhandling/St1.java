package com.stringhandling;

import java.util.Scanner;

public class St1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String s1= "";
		for(int i=s.length()-1;i>=0;i--) {
			s1+=s.charAt(i);
		}
		byte[] ch=s1.getBytes();
		String rev=new String(ch);
		System.out.println(rev);

	}
}
