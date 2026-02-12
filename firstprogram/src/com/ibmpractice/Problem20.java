package com.ibmpractice;

import java.util.Scanner;

public class Problem20 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] a=s.split(" ");
		String rev="";
		for(String w:a) {
			for(int i=w.length()-1;i>=0;i--) {
				rev+=w.charAt(i);
			}
			
		}
		

	}

}
