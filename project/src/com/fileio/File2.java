package com.fileio;

import java.io.File;
import java.io.IOException;

public class File2 {

	public static void main(String[] args) throws IOException  {
		File f=new File("C:\\Users\\saipa\\OneDrive\\Documents\\hello.txt");
		if(f.exists()) {
			System.err.println("File with this name already exists");
		}
		else {
			f.createNewFile();
		}
		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());
		System.out.println(f.getTotalSpace());
		System.out.println(f.getFreeSpace());
		System.out.println(f.getUsableSpace());
	}

}
