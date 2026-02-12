package com.stringhandling;

import java.util.Scanner;

public class St9 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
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
			System.out.println(s.charAt(i)+" = "+count);
			
		}
//		int[] a= {1,2,3,2,1,4,2};
//		for(int i=0;i<a.length;i++) {
//			boolean status=false;
//			for(int j=i+1;j<a.length;j++) {
//				if(a[i]==a[j]) {
//					status=true;
//
//				}
//			}
//			if(status) {
//				System.out.print(a[i]+" ");
//			}
//		}

	}

}
