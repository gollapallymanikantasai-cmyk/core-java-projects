package com.dsa;

public class LinearSearch {

	public static void main(String[] args) {
		
		int[] a= {1,2,3,4,5};
		int key=4;
		for(int i=0;i<a.length;i++) {
			if(a[i]==key) {
				System.out.println("position: "+i);
				break;
			}
		}
		

	}

}
