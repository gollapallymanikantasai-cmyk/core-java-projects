package com.arrayspractice;

public class P1 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,8,7};
		int start=0;
		int end=a.length-1;
		boolean status=false;
		for(int i=0;i<end;i++) {
			int temp=a[i];
			a[i]=a[end];
			a[end]=temp;
//			start++;
			end--;
		}
	   
		for(int e:a) {
			System.out.print(e+" ");
		}

	}

}
