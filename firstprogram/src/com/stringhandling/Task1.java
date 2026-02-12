package com.stringhandling;


import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] s1=s.split(" ");
		int max=0;
		String t="";
		for(int i=0;i<s1.length;i++) {
			int count=0;
			for(int j=0;j<s1[i].length();j++) {
				count++;
			}
			if(count>max) {
				max=count;
				t=s1[i];
			}
		}
		System.out.println(t);

	}

}
