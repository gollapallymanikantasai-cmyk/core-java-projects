package com.dailytasks;

public class SortingArrays {

	public static void main(String[] args) {
		String[] a= {"cat","apple","banana","act"};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-1;j++) {
				if(a[j].compareTo(a[j+1])>0) {
					String temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		for(String s:a) {
			System.out.print(s+" ");
		}

	}

}
