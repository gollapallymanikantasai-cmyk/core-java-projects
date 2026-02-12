package com.multithreading;

class Thread11 extends Thread{
	
	public void run() {
		for(int i=0;i<=50;i++) {
			System.out.println("Thread1: "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class Sleep {

	public static void main(String[] args) {
		Thread11 t11=new Thread11();
		t11.start();
		t11.interrupt();

	}

}
