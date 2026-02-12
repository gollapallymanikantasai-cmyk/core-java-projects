package com.arrayspractice;

public class ReverseAnArray {

	public static void main(String[] args) {
		
		int[] a= {1,2,3,4,5,6,7,8};
		int end=a.length-1;
		for(int i=0;i<end;i++) {
			int temp=a[i];
			a[i]=a[end];
			a[end]=temp;
			end--;
		}
		for(int e:a) {
			System.out.print(e+" ");
		}

	}

}
