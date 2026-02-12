package com.dailytasks;

import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String r="";
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(Character.isDigit(c)) {
				char prev=s.charAt(i-1);
				int num=Integer.parseInt(c+"");
				for(int j=0;j<num;j++) {
					r+=prev;
				}
			}
		}
		System.out.println(r);

	}

}
