package com.arrayspractice;

public class Array32 {

	public static void main(String[] args) {
		int[] a= {5,0,1,0,0};
		int start=0;
		int end=a.length-1;
		for(int i=0;i<a.length;i++) {
			while(start<end) {
				if(a[start]==0) {
					int temp=a[start];
					a[start]=a[end];
					a[end]=temp;
					end--;
				}else {
					start++;
				}
				
			}
		}
		for(int e:a) {
			System.out.print(e+" ");
		}

	}

}
