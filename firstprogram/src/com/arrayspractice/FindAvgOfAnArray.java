package com.arrayspractice;

public class FindAvgOfAnArray {

	public static void main(String[] args) {
		int[] a= {3,4,5,6,7};
		int sum=0;
		for(int e:a) {
			sum+=e;
		}
		System.out.println("avg :"+sum/a.length);

	}

}
