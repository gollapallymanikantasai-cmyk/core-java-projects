package com.ibmpractice;

import java.util.Scanner;

public class Problem18 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		for(int i=0;i<s.length();i++) {
			int count=0;
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
				}		
			}
			if(count==0) {
				System.out.print(s.charAt(i)+" ");
			}
		}

	}

}
