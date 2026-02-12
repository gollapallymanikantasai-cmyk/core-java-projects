package com.ibmpractice;

import java.util.Scanner;

public class Problem15 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String s0=s.toLowerCase();
		int count=0;
		for(int i=0;i<s0.length();i++) {
			char c=s0.charAt(i);
			if(c==('a')|| c=='e'||c=='i'||c=='o'||c=='u') {
				count++;
			}
		}
		System.out.println(count);

	}

}
