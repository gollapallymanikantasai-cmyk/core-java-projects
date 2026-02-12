package com.arrayspractice;

public class Array30 {
// missig sequence in array
	public static void main(String[] args) {
		
		int[] a= {1,2,3,5,7};
		int tem=1;
		int s=0;
		for(int i=0;i<a.length;i++) {
			while(tem<a[i]) {
				s=tem;
				System.out.print(s+" ");
				tem++;
			}
			tem++;
		}
		
	}

}
