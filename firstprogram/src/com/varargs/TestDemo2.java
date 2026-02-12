package com.varargs;


public class TestDemo2 {
	
	int add(int... n) {
		int sum=0;
		for(int e:n) {
			sum+=e;
		}
		return sum;
	}
	public static void main(String[] args ) {
		
		TestDemo2 t=new TestDemo2();
		int s=t.add(1,2,3,4);
		System.out.println(s);
		s+=1;
		System.out.println(s);

	}

}
