package com.stringhandling;

import java.util.Scanner;

public class KeywordHighlighter {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine().toLowerCase();
		String k=sc.next().toLowerCase();
		String[] a=s.split(" ");
		String[] a1=k.split(",");
		for(int i=0;i<a1.length;i++) {
			for(int j=0;j<a.length;j++) {
				if(a1[i].equals(a[j])) {
					a[j]=a[j].replaceAll(a[j], "["+a1[i]+"]");
				}
			}
		}
		
	  for(String e:a) {
		  System.out.print(e.substring(0,1).toUpperCase()+e.substring(1).toLowerCase());
	  }

		
	

	}

}
