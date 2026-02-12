package com.dailytasks;

public class Waterpool {

	public static void main(String[] args) {
		
		int[] a= {1,8,5,7,4,9,8,7};
		int max=0;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				int height=Math.min(a[i], a[j]);
				int width=j-i;
				int area=width*height;
				if(area>max) {
					max=area;
				}
			}
		}
		System.out.println(max);
	}

}
