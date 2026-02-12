package com.stringhandling;

public class Task4 {

	public static void main(String[] args) {
		String[] s= {"ab","ecd","cd","klmnop","rtgy"};
		for(int i=0;i<s.length;i++) {
			for(int j=0;j<s.length-1;j++) {
				if(s[j+1].length()<s[j].length()) {
					String temp=s[j];
					s[j]=s[j+1];
					s[j+1]=temp;
				}
			}
		}
		for(String e:s) {
			System.out.print(e+" ");
		}
	}

}
