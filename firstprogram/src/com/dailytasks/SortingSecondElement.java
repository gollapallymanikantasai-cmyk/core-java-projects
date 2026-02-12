package com.dailytasks;

public class SortingSecondElement {

	public static void main(String[] args) {
		int[] a= {90,82,73,66,54,91};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-1;j++) {
				int rem=a[j]%10;
				int rem1=a[j+1]%10;
				if(rem>rem1) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		for(int e:a) {
			System.out.print(e+" ");
		}
	}
}
