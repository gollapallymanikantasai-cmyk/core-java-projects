package com.java8features;

interface Test {
	void add();

}

class Test1 implements Test {

	@Override
	public void add() {

		System.out.println(1 + 1);

	}

	void hello() {
		System.out.println("hello");
	}

}

public class TestDemo3 {

	public static void main(String[] args) {

		Test1 t = new Test1();
		t.add();
		t.hello();

		Test t1 = new Test() {

			@Override
			public void add() {
				System.out.println("add");
			}

			public static void hello() {
				System.out.println("hii");
			}
		};


	}

}
