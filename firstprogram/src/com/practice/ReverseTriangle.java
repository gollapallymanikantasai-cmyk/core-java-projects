package com.practice;

public class ReverseTriangle {

	public static void main(String[] args) {
		int n=3;
		int start=1;
		int end=5;
		for(int i=1;i<=n;i++) {
			for(int s=0;s<i;s++) {
				System.out.print(" ");
			}
			for(int j=start+i;j<=end-i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		}
	}


