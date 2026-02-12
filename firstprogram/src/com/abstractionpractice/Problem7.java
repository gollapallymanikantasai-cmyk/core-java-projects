package com.abstractionpractice;

interface Camera{
	void pixels();
	void flash();
	 default void display() {
		System.out.println("pro cameraaa");
	}
}

interface Phone{
	void flash();
	void settings();
	void games();
}

public class Problem7 implements Camera,Phone {

	
	@Override
	public void settings() {
		System.out.println("about device");
	}

	@Override
	public void games() {
		System.out.println("subway surfers");
	}

	@Override
	public void pixels() {
		System.out.println("64mpx");
	}

	@Override
	public void flash() {
		System.out.println("on");
	}
	public static void main(String[] args) {
		
		Problem7 p=new Problem7();
		p.games();
		p.pixels();
		p.flash();
		p.settings();

	}


}
