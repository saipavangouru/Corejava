package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriter1 {

	public static void main(String[] args) throws IOException   {
		FileWriter fw=new FileWriter("C:\\Users\\saipa\\OneDrive\\Documents\\hello1.txt");
		
		//writes a single character
		fw.write(65);
		fw.write('\n');
		fw.write(100);
		fw.write('\n');
		fw.write("A");
		fw.write('\n');
		fw.write("hi hello");
		fw.write('\n');
		fw.write("world");
		fw.flush();
		fw.close();
		

	}

}
