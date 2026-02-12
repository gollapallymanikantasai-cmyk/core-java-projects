package com.pack2;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		int p=0;
		int d=0;
		String s="";
		s+=n;
		if(n<0) {
			System.out.println("invalid");
		}else {
			for(int i=s.length()-1;i>=0;i--) {
				char c=s.charAt(i);
				if(c=='1') {
					d+=1*(int) Math.pow(2, p);
				}else if(c=='0') {
					d+=0*(int)Math.pow(2, p);
				}
				p++;
			}
		}
		
		System.out.println(d);
	}

}
