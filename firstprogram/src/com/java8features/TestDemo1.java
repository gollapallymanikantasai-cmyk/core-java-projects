package com.java8features;

interface TestInf{
	void hello();
}

class Hello implements TestInf {

	@Override
	public void hello() {
		System.out.println("hello world");
		
	}

}

public class TestDemo1 {

	public static void main(String[] args) {
		TestInf t1=()->{
		  System.out.println("hello");
		};
		TestInf t2=new Hello();
		t1.hello();
		t2.hello();

	}

}
