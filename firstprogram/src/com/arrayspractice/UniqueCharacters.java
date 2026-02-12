package com.arrayspractice;

public class UniqueCharacters {

	public static void main(String[] args) {
		char[] a= {'a','b','c'};
		char[] b= {'c','d','e'};
		char[] c=new char[a.length+b.length];
		int start=0;
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		for(int i=a.length;i<c.length;i++) {
			c[i]=b[start];
			start++;
		}
		for(int i=0;i<c.length;i++) {
			int count=0;
			for(int j=0;j<c.length;j++) {
				if(c[i]==c[j]) {
					count++;
				}
			}
			if(count==1) {
				System.out.print(c[i]+" ");
			}
		}
		

	}

}
