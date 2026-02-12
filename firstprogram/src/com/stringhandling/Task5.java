package com.stringhandling;

import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] s1=s.split(" ");
		for(String a:s1) {
			System.out.print(a.substring(0,1).toUpperCase()+a.subSequence(1, a.length())+" ");
		}

	}

}
