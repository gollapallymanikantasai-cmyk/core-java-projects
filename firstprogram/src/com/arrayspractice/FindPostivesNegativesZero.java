package com.arrayspractice;

public class FindPostivesNegativesZero {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, -1, 3, -12, 1, -3, 0, 0, 0 };
		int pos = 0;
		int neg = 0;
		int zero = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] > 0) {
				pos++;
			}else if(a[i]<0) {
				neg++;
			}else {
				zero++;
			}
		}
		System.out.println("pos: "+pos);
		System.out.println("neg: "+neg);
		System.out.println("zero: "+zero);

	}

}
