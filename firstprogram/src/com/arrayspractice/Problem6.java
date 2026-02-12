package com.arrayspractice;

public class Problem6 {

	public static void main(String[] args) {
		int[] a= {1,5,4,3};
		boolean status=false;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-1;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					status=true;
				
				}
			}
		}
		for(int e:a) {
			System.out.print(e+" ");
		}
		if(!status) {
			System.out.println("sorted");
		}else {
			System.out.println("not sorted");
		}

	}

}
