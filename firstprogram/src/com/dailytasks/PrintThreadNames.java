package com.dailytasks;

public class PrintThreadNames extends Thread {

	public static void main(String[] args) {
		
		PrintThreadNames p=new PrintThreadNames();
		PrintThreadNames p1=new PrintThreadNames();
		PrintThreadNames p2=new PrintThreadNames();
		PrintThreadNames p3=new PrintThreadNames();
		PrintThreadNames p4=new PrintThreadNames();
		p.start();
        p1.start();
        p2.start();
        p3.start();
        p4.start();
        System.out.println(Thread.currentThread());
        p1.hii();
	}
	
	void hii() {
		System.out.println(Thread.currentThread());
	}
	public void run() {
		
			System.out.println("hello from "+Thread.currentThread().getName());
		
	}
	
	

}
