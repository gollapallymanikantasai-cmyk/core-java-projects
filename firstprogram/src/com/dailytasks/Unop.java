package com.dailytasks;

public class Unop {

	public static void main(String[] args) {

		int x = 5, y = 10;
		int z = x++ + --y + ++x - y--;//5+9+7-9=12
		System.out.println(z);

	}

}
