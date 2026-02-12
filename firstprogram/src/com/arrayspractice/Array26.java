package com.arrayspractice;

public class Array26 {
	
	public static void main(String[] args) {
		int[][] a= {{1,2,3},{4,5,6}};
		int[][] a1= {{1,2,3},{3,4,3}};
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length;j++) {
				a[i][j]=(a[i][j]*a1[i][j])+(a[i][j]*a1[i+1][j]);
			}
		}
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	}

}
