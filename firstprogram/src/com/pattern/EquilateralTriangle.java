package com.pattern;

public class EquilateralTriangle {

	public static void main(String[] args) {
		
		int n=4;
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				
				if(k>=1 && k<n) {	
					if(k==i) {
						System.out.print("*");
					}else {
						System.out.print(" ");
					}
				}
				
			}
			for(int l=1;l<i;l++) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
