package com.collectionss;

public class Test15 {

	public static void main(String[] args) {
		int[] a= {5,3,9,5,1};
		for(int i=0;i<a.length;i++) {
			int count=0;
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					count++;
				}
			}
			if(count==1) {
				System.out.println(a[i]);
			}
		}

	}

}
