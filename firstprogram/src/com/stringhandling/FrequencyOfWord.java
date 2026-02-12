package com.stringhandling;

import java.util.Scanner;

public class FrequencyOfWord {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String[] a= {"word","apple","word"};
		boolean[] b=new boolean[a.length];
		for(int i=0;i<a.length;i++) {
			int count=0;
			if(b[i]) {
				continue;
			}
			for(int j=0;j<a.length;j++) {
				if(a[i].equals(a[j])) {
					b[j]=true;
					count++;
				}
			}
			if(count>0) {
				System.out.println(a[i]+" "+count);
			}
		}
		

	}

}
