package com.dailytasks;

public class Array7 {

	public static void main(String[] args) {
		int[][] a= {{1,2,3},{4,5,6}};
		int[][] b= {{7,8,9},{10,11,12}};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				a[i][j]=a[i][j]+b[i][j];
			}
		}
		for(int[] e:a) {
			for(int s:e) {
				System.out.print(s+" ");
			}
			System.out.println();
		}

	}

}
