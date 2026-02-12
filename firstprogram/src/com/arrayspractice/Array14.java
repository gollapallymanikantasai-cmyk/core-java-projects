package com.arrayspractice;

public class Array14 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,7};
		int temp=0;
		for(int i=0;i<a.length;i++) {
			if(i+1!=a[i]) {
				temp=i+1;
				break;
			}
		}
		System.out.println(temp);

	}

}
