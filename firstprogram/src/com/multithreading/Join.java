package com.multithreading;

class Thread1 extends Thread{
	public void run() {
		int sum=0;
		for(int i=0;i<=50;i++) {
			System.out.println("thread 1: "+i);
			sum=sum+i;
		}
		System.out.println("thread 1 sum: "+sum);
	}
}
class Thread2 extends Thread{
	
	Thread3 t3;
	
	Thread2(Thread3 t3){
		this.t3=t3;
	}
	public void run() {
		int sum=0;
		for(int i=50;i<=100;i++) {
			System.out.println("thread 2: "+i);
			if(i==75) {
				try {
					t3.join();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			sum=sum+i;
		}
		System.out.println("thread 2 sum: "+sum);
	}
}
class Thread3 extends Thread{
	public void run() {
		int sum=0;
		for(int i=100;i<=150;i++) {
			System.out.println("thread 3: "+i);
			sum=sum+i;
		}
		System.out.println("thread 3 sum: "+sum);
	}
}

public class Join {

	public static void main(String[] args) {
		
		Thread1 t1=new Thread1();
		Thread3 t3=new Thread3();
		Thread2 t2=new Thread2(t3);
		t1.start();
		t2.start();
		t3.start();

	}

}
