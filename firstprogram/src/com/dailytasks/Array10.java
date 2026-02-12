package com.dailytasks;

public class Array10 {

	public static void main(String[] args) {
		int[][] a= {{1,2},{2,10},{8,9},{1,3}};
		for(int i=0;i<a.length;i++) {
			int start=a[i][0];
			int end=a[i][1];
			for(int j=0;j<a.length;j++) {
				int start2=a[j][0];
				int end2=a[j][1];
				if(i==j) {
					continue;
				}
				if(start<=start2 && end2<=end) {
					System.out.println();
				}
				
			}
	
		}
	}
}
