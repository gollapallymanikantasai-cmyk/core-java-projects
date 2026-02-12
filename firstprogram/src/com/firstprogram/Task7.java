package com.firstprogram;

// 

class Tempconverter {
	int c = 98;
	double e= c;
	double f = (e * 9 / 5) + 32;
	
}

class Celsiusconverter{
     double f=208.4;
     int c=(int)(f-32)*5/9;
     
     int a=1234;
     byte b=(byte)a;
     
     float f1=123.567890123459f;
     int i2=(int)f1;
      // explicit 
}

public class Task7 {

	public static void main(String[] args) {

		Tempconverter t = new Tempconverter();
		Celsiusconverter c=new Celsiusconverter();
		System.out.println("farheneit value: "+t.f);
		System.out.println("celsius value: "+c.c);
		System.out.println(c.f1);

	}

}
