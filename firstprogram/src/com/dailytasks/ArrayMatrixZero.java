package com.dailytasks;

public class ArrayMatrixZero {
	public static void main(String[] args) {
		int[][] a= {{1,1,0},{1,1,1},{0,1,1}};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(a[i][i]==a[i][j]) {
					
						a[i][j]=0;
						
					
				}
					
			}
		}
		for(int[] e:a) {
			for(int ee:e) {
				System.out.print(ee+" ");
			}
			System.out.println();
		}
	}

}
