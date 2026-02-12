package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class PrinttOutPut {

	public static void main(String[] args) throws FileNotFoundException {
		PrintWriter pw=new PrintWriter("C:\\Users\\USER\\corejavaworkspace\\sai.txt");
		pw.println("hello world i am chitti ");
		pw.flush();

	}

}
