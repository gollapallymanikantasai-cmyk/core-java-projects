package com.abstractionpractice;

interface Logger{
	
	
	private void log(String message) {
		System.out.println(message);
	}
	
	
	default void info() {
		log("hello");
	}
	
	default void error() {
		log("error");
	}
}

public class Problem8 {

	public static void main(String[] args) {

	}

}
