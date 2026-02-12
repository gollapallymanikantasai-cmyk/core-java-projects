package com.patternpractice;

public class Pattern13 {

	public static void main(String[] args) {
		int n=5;
		int h=n;
		
		for(int i=1;i<=n;i++) {
			int k=n;
			for(int j=1;j<=i;j++) {
				System.out.print(k);
				k--;
			}
			for(int l=n;l>i;l--) {
				System.out.print(h);
			}
			h--;
			System.out.println();
			
		}

	}

}
