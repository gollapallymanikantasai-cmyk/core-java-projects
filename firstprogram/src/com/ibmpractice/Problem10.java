package com.ibmpractice;

public class Problem10 {

	public static void main(String[] args) {
		int[] a= {1,2,0,0,3,4};
		int start=0;
		int end=a.length-1;
		for(int i=start;i<end;i++) {
			if(a[i]==0) {
				int temp=a[i];
				a[i]=a[end];
				a[end]=temp;
				end--;
			}
			
		}
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}

	}

}
