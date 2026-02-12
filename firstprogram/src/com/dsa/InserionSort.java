package com.dsa;

import java.util.Arrays;

public class InserionSort {

	public static void main(String[] args) {
		
		int[] a= {3,2,1,4,5,8,6};
		for(int i=1;i<a.length;i++) {
			int temp=a[i];
			int j=i;
			while(j>0&&temp<a[j-1]) {
				a[j]=a[j-1];
				a[j-1]=temp;
				j-=1;
			}
			
		}
		System.out.println(Arrays.toString(a));

	}

}
