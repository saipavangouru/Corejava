package com.fileio;

import java.io.File;
import java.io.IOException;

public class File3 {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\saipa\\OneDrive\\Documents\\sai");
		f.mkdir();
		File f1=new File(f,"hello1.txt");
		
		f1.createNewFile();
		File f2=new File("C:\\Users\\saipa\\OneDrive\\Documents");
		String names[]=f2.list();
		int count=0;
		for(String name:names) {
			System.out.println(name);
			count++;
			
		}
		System.out.println(count);

	}

}
