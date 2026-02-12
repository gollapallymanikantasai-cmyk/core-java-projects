package com.ibmpractice;

public class Problem13 {

	public static void main(String[] args) {
		String s="hello";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char c=s.charAt(i);
			rev+=c;
		}
        System.out.println(rev);
	}

}
