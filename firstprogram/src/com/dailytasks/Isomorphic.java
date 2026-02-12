package com.dailytasks;

import java.util.Scanner;

public class Isomorphic {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String s1 = sc.next();
		boolean status =true;
		if (s.length() != s1.length()) {
			System.out.println("not an isomorphic");
		} else {
			for (int i = 0; i < s.length(); i++) {
				char c=s.charAt(i);
				char c1=s1.charAt(i);
				if(s.indexOf(c)!=s1.indexOf(c1) || s.lastIndexOf(c)!=s1.lastIndexOf(c1)) {
					status=false;
				}
			}
		}
		if(status) {
			System.out.println("isomorphic");
		}else {
			System.out.println("not an isomorphic");
		}
		

	}

}
