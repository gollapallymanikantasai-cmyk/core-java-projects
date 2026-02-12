package com.arrayspractice;

public class Problem3 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int even=0;
		int odd=0;
		for(int e:a) {
			if(e%2==0) {
				even++;
			}else {
				odd++;
			}
		}
		System.out.println("Even: "+even);
		System.out.println("odd: "+odd);

	}

}
