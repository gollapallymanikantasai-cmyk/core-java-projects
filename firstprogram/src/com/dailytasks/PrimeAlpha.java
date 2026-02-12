package com.dailytasks;

public class PrimeAlpha {

	public static void main(String[] args) {
	String s="";
		for(char a='A';a<='Z';a++) {
			s+=a;
		}
		for(int i=1;i<=26;i++) {
			boolean isBoolean=true;
			if(i<=1) {
				isBoolean=false;
			}
			for(int j=2;j<=i/2;j++) {
				if(i%j==0) {
					isBoolean=false;
				}
			}
			if(isBoolean) {
				System.out.print(s.charAt(i-1)+" ");
			}
		}
	}

}
