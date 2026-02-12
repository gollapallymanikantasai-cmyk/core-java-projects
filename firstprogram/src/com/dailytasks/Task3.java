package com.dailytasks;

import java.util.Scanner;

public class Task3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		boolean[] b=new boolean[s.length()];
		for(int i=0;i<s.length();i++) {
			if(b[i]) {
				continue;
			}
			int count=0;
			for(int j=0;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
					b[j]=true;
				}
			}
			System.out.print(s.charAt(i)+""+count);
		}
	}
}
