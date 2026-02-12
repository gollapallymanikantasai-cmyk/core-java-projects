package com.arrays;

public class Array17 {

	public static void main(String[] args) {
		int[] a= {1,2,0,0,3,5};
		int start=0;
		int end=a.length-1;
		for(int i=0;i<a.length;i++) {
			while(start<end) {
				if(a[start]==0) {
					int temp=a[start];
					a[start]=a[end];
					a[end]=temp;	
				}
				start++;
				end--;
			}
			
		}
		for(int e:a) {
			System.out.print(e+" ");
		}

	}

}
