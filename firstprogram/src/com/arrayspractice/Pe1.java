package com.arrayspractice;

public class Pe1 {

	public static void main(String[] args) {
		int[] a= {1010,1000,2000,1050};
		for(int i=0;i<a.length;i++) {
			String s="";
			 for(int j=a[i];j>0;j/=10) {
				 int rem=j%10;
				 s=s+rem;
			 }
			 System.out.print(s+" ");
			
		}


	}

}
