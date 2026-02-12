package com.arrayspractice;

public class Pr9 {

	public static void main(String[] args) {
		int[] a= {1,1,2,1,2,3,4,4,5};
		for(int i=0;i<a.length;i++) {
 			boolean status=false;
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					status=true;
				}
			}
			if(!status) {
				System.out.print(a[i]+" ");
			}
		}

	}

}
