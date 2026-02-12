package com.firstprogram;

public class TestDemo1 {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("mani");
		System.out.println(Class.forName("com.firstprogram.student"));
		
		// by downloading MySql we can create class path so it is called as application class loader
		System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));
        
	}

}
