package com.arrayspractice;

public class Array24 {

	public static void main(String[] args) {
		
		int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
		int[][] a1= {{1,2,3},{4,5,6},{7,8,9}};
        int[][] a2=new int[3][3];
        for(int i=0;i<a.length;i++) {
        	for(int j=0;j<a.length;j++) {
        		a[i][j]=a[i][j]+a1[i][j];
        	}
        }
        for(int i=0;i<a2.length;i++) {
        	for(int j=0;j<a2.length;j++) {
        		System.out.print(a[i][j]+" ");
        	}
        	System.out.println();
        }

	}

}
