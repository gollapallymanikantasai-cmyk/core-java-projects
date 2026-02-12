package com.ibmpractice;

import java.util.Scanner;

public class Problem27 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		for(int i=0;i<s.length();i++) {
			boolean status=false;
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					status=true;
				}
			}
			if(!status) {
				System.out.println(s.charAt(i));
			break;
			}
			

		}

	}

}
