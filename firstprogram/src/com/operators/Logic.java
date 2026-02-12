package com.operators;

public class Logic {

	public static void main(String[] args) {
       System.out.println(true && true);
       System.out.println(true&&false);
       System.out.println(false && true);
       System.out.println(false && false);
       
       int a=100;
       int b=200;
       System.out.println("************&&*********************");
       System.out.println(a<b && b>a);
       System.out.println(a<b && a>b);
       System.out.println(a>b && a<b);
       System.out.println(a>b && b<a);
       
       System.out.println("************||**************");
       System.out.println(a<b || b>a);
       System.out.println(a<b || a>b);
       System.out.println(a>b || a<b);
       System.out.println(a>b || b<a);
       
       System.out.println("************!**************");
       System.out.println(!(a<b && b>a));
      

	}

}
