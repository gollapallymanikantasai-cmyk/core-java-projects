package com.stringhandling;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String s1=sc.next();
		
		
		if(s1.length()==s.length()) {
			char[] c=s.toCharArray();
			char[] c1=s1.toCharArray();
			Arrays.sort(c);
			Arrays.sort(c1);
			if(Arrays.equals(c, c1)) {
				System.out.println("Anagram");
			}else {
				System.out.println("not an anagram");
			}
		}else {
			System.out.println("not an anagram");
		}
		
	}

}
