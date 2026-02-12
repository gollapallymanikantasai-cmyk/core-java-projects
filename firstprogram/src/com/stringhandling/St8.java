package com.stringhandling;

import java.util.Scanner;

public class St8 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] a=s.split(" ");
		for(int i=0;i<a.length;i++) {
			String rev="";
			for(int j=a[i].length()-1;j>=0;j--) {
				rev+=a[i].charAt(j);
			}
			System.out.print(rev+" ");
		}

	}

}
