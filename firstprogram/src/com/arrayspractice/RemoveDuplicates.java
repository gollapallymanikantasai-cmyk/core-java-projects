package com.arrayspractice;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		int [] a= {1,2,21,2,2,1};
		boolean[] b=new boolean[a.length];
		for(int i=0;i<a.length;i++) {
			if(b[i]) {
				continue;
			}
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					b[j]=true;
				}
			}
			
			if(b[i]) {
				System.out.print(a[i]+" ");
			}
		}

	}

}
