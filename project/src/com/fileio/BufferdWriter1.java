package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferdWriter1 {

	public static void main(String[] args) throws IOException {
		FileWriter fw=new FileWriter("C:\\Users\\saipa\\OneDrive\\Documents\\hello2.txt",true);
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("Hello World");
		bw.newLine();
		bw.write("A");
		bw.newLine();
		bw.write(100);
		bw.newLine();
		bw.flush();
		bw.close();
		fw.close();
	}

}
