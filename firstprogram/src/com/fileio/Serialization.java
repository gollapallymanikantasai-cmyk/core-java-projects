package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	String name="mani";
	transient String password="mani123";
}

public class Serialization {

	public static void main(String[] args) throws IOException {
		
		Employee e=new Employee();
		FileOutputStream fos=new FileOutputStream("C:\\Users\\USER\\corejavaworkspace\\mani.ser");
		ObjectOutputStream os=new ObjectOutputStream(fos);
		os.writeObject(e);
		fos.flush();
		

	}

}
