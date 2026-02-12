package com.ibmpractice;

import java.util.Scanner;

public class Problem16 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] s1=s.split(" ");
		String s2="";
		int max=0;
		for(int i=0;i<s1.length;i++) {
			for(int j=0;j<s1[i].length();j++) {
				if(s1[i].length()>max) {
					max=s1[i].length();
					s2=s1[i];
				}
			}
				
		}
		System.out.println("max words: "+max);
		System.out.println("longest word: "+s2);
	}

}
