package com.dsa;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		boolean swapped=false;

		int[] a= {5,4,3,2,1,6};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					swapped=true;
				}
			}
			

		}
		if(swapped) {
			System.out.println(Arrays.toString(a));

		}
		
	}

}
