package com.gut;

public class FirstrepeatingElement {

	public static void main(String[] args) {
		
		int[] a= {1,2,1,4,2};
		boolean status=false;
		for(int i=0;i<=a.length;i++ ) {
			int repeated_num=0;
			for(int j=0;j<a.length;j++) {
				if(i!=j && a[i]==a[j]) {
					repeated_num=a[i];
					status=true;
				}
			}
			if(status) {
				System.out.println(repeated_num);
				break;
			}
		}

	}

}
