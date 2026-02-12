package com.stringhandling;

public class Str1 {

	public static void main(String[] args) {
		String[] s= {"adithya kphb","dad","sis","manikantasai","mom"};
		 
		for(int i=0;i<s.length;i++) {
			String s1="";
			for(int j=0;j<s[i].length();j++) {
				s1=s[i].charAt(j)+s1;
				
			}
			if(s1.equals(s[i])) {
				s[i]=s[i].substring(0,1).toUpperCase()+s[i].substring(1).toLowerCase()+" ";
			}

		}
		for(String e:s) {
			System.out.print (e+" ");
		}

	}

}
