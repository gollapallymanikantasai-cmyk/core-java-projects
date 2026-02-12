package com.arrayspractice;

public class Array21 {

	public static void main(String[] args) {
		int[] a= {5,4,3,2,1};
		int small=9;
		int secSmall=9;
		for(int i=0;i<a.length;i++) {
			if(a[i]<small) {
				secSmall=small;
				small=a[i];
			}else if(a[i]<secSmall && a[i]!=small){
				secSmall=a[i];
			}
		}
		System.out.println(secSmall);

	}

}
