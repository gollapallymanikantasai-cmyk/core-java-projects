package com.allproblems;

public class FibonacciSeries {

	public static void main(String[] args) {
		int prev=0;
		int pres=1;
		int fut=0;
		for(int i=1;i<=10;i++) {
			System.out.print(prev+" ");
			fut=prev+pres;
			prev=pres;
			pres=fut;
		}

	}

}
