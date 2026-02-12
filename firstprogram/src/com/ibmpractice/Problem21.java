package com.ibmpractice;

import java.util.Scanner;

public class Problem21 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String r="";
		for(int i=0;i<s.length();i++) {
			boolean status=false;
			for(int j=0;j<i;j++) {
				if(s.charAt(i)==s.charAt(j)) {
					status=true;
				}
			}if(!status) {
				r+=s.charAt(i);
			}
			

		}
System.out.println(r);
	}

}
