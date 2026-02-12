package com.multithreading;

class Resource{
	int i;
	Boolean status=false;
	synchronized public void put(int i) throws InterruptedException {
		while(status) {
			wait();
		}
		this.i=i;
		System.out.println("put: "+i);
		status=true;
		notify();
	}
	
	synchronized public void get() throws InterruptedException {
		while(!status){
			wait();
		}
		System.out.println("get: "+i);
		status=false;
		notify();
	}
	
}
class Producer implements Runnable{
	Resource r;
	
	Producer(Resource r){
		this.r=r;
		
	}

	@Override
	public void run() {
		int i=0;
		
		while(true) {
			try {
				r.put(i++);
				
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
	
}

class Consumer implements Runnable{
	
	Resource r;
	Consumer(Resource r){
		this.r=r;
	}
	
	

	@Override
	public void run() {
		
		while(true) {
			try {
				r.get();
			
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}	
	}	
}
public class ProducerConsumerProblem {

	public static void main(String[] args) {
		Resource r=new Resource();
		Producer p =new Producer(r);
		Consumer c=new Consumer(r);
		
		new Thread(p, "Producer").start();
        new Thread(c, "Consumer").start();
	}
}
