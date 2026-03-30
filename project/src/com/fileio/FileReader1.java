package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileReader1 {

	public static void main(String[] args) throws IOException  {
		File f = new File("C:\\Users\\saipa\\OneDrive\\Documents\\hello1.txt");
		// f.createNewFile();
		FileReader fr = new FileReader(f);

		// Reads a single character
		int a = fr.read();
		while (a != -1) {
			System.out.print((char) a);
			a = fr.read();
		}
		fr.close();

	}

}
