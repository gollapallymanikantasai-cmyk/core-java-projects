package com.arrays;

public class Array16 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,7,8};
		int start=1;
		int temp=0;
		int end=a.length-1;
		for(int i=0;i<a.length;i++) {
			while(start<a[i]){
				temp=start;
				start++;
			}
			start++;
		}
		System.out.println(temp);

	}

}
