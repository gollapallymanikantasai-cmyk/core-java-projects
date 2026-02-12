package com.arrayspractice;

public class Array27 {

	public static void main(String[] args) {
		int[] a= {2,3,1,5,4};
		int temp=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j+1]<a[j]) {
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		} 
		for(int e: a) {
			System.out.print(e+" ");
		}

	}

}
