package com.casestudy;

public class HospitalSystem {

	public static void main(String[] args) {
		int[][] a= {{0,1,0,0,1},{1,1,1,0,0},{0,0,0,1,0},{1,0,1,0,0}};
		int count=0;
		int count2=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(a[i][j]==0) {
					count2++;
				}else {
					count++;
				}
			}
		}
		System.out.println("empty beds: "+count2);
		System.out.println("occupied beds: "+count);

	}

}
