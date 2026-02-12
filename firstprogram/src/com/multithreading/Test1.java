package com.multithreading;

public class Test1 extends Thread {
	 
	int i;
	Test1(int i){
		this.i=i;
	}
	
	public void run() {
		System.out.println("hello"+i);
	}

	public static void main(String[] args) {
		System.out.println("main method started!");
		Test1 t1=new Test1(1);
		t1.start();
		Test1 t2=new Test1(2);
		t2.start();
		Test1 t3=new Test1(3);
		t3.start();
		System.out.println("main method ended!");


		
          
	}

}
