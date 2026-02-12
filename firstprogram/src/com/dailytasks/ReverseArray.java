package com.dailytasks;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr= {12,305,44,9};
		for(int i=0;i<arr.length;i++) {
			int rev=0;
			int rem=0;
			
			for(int j=arr[i];j>0;j/=10) {
				 rem=j%10;
				 rev=rev*10+rem;
				 arr[i]=rev;
			}
			System.out.print(arr[i]+",");
		}
		
		;

	}

}
