package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class PrintWriter1 {

	public static void main(String[] args) throws FileNotFoundException  {
		PrintWriter pw=new PrintWriter("C:\\Users\\saipa\\OneDrive\\Documents\\hello4.txt");
		pw.println('A');
		pw.println(97);
		pw.println(false);
		pw.println("Hello");
		pw.println(75.65);
		pw.close();
		

	}

}
