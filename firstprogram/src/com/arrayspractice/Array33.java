package com.arrayspractice;

public class Array33 {
//bubble sort
	public static void main(String[] args) {
		
		int[] a= {1,2,4,7,6};
		int count=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-1;j++) {
				if(a[j+1]<a[j]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					count++;
				}
			}
		}
		if(count>=1) {
			for(int e:a) {
				System.out.print(e+" ");
			}
		}else {
			System.out.println("its already sorted!!");
			for(int e:a) {
				System.out.print(e+" ");
			}
		}
		

	}

}
