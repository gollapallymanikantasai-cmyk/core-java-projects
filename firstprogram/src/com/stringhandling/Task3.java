package com.stringhandling;

import java.util.Scanner;

public class Task3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] s1=s.split(" ");
		int n=1;
		String s2="";
		for(String e:s1) {
			for(String word:s1) {
				if(word.contains(n+"")) {
					s2+=word.replace(n+"", " ");
					n++;
				}
			}
		}
		System.out.println(s2);

	}

}
