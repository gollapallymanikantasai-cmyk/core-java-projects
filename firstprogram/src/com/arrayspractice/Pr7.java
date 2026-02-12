package com.arrayspractice;

public class Pr7 {

	public static void main(String[] args) {
		int[] a= {1,2,2,2,2,3,3,3};
		int n=a.length;
		int temp=0;
        int min=9;
		for(int i=0;i<a.length;i++) {
			int count=0;
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					count++;
				}
			}
			if(count>a[i]/2) {
				temp=temp*10+a[i];
			}
		}
		for(int i=temp;i>0;i/=10) {
			int rem=i%10;
			if(rem<min) {
				min=rem;
			}
		}
		System.out.println(min);

	}

}
