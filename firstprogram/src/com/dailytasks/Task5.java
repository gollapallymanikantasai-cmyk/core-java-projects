package com.dailytasks;

import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] a=s.split("");
		int n=1;
		String rev="";

//		for(int i=0;i<a.length;i++) {
//			for(int j=0;j<a[i].length();j++) {
//				if(a[i].contains(n+"")) {
//					rev+=a[i].charAt(j);
//					n++;
//				}
//			}
//		}
//		System.out.println(rev);
		for(String e:a) {
			for(String b:a) {
				if(b.contains(n+"")) {
					rev+=b;
					n++;
				}
			}
		}
		System.out.print(rev);

	}

}
