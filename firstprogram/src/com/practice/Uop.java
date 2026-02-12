package com.practice;

public class Uop {
	


	public static void main(String[] args) {
		
		int x=5;
		int y=10;
		
		System.out.println(x++);//5-->6
		System.out.println(x--);//6-->5
		System.out.println(++x);//6
		System.out.println(x++);//6-->7
		System.out.println(y--);//10-->9
		System.out.println(--y);//8

		System.out.println(--y);//7
		System.out.println(y++);//7-->8
		
		System.out.println(x++ + y++ + y-- + ++x + --x + --y);
                         //7-8   8-9   9-8   9      8    7
	}

}
