package com.arrayspractice;

public class P2 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,4,3};
		for(int i=0;i<a.length;i++) {
			int count=1;
			boolean status=false;
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					status=true;
					count++;
				}
			}
			if(status) {
				System.out.println(a[i]+""+count);
			}
			
			
		}

	}

}
