package com.ibmpractice;

import java.util.Scanner;

public class Problem24 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] s1=s.split(" ");
        String ss="";
		for(int i=0;i<s1.length;i++) {
			String rev="";
			for(int j=s1[i].length()-1;j>=0;j--) {
				rev+=s1[i].charAt(j);
			}
			ss+=rev+" ";
		}
		 
	 
	  System.out.println(ss.trim());


	}

}
