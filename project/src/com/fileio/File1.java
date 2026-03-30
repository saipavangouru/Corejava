package com.fileio;

import java.io.File;
import java.io.IOException;

public class File1 {

	public static void main(String[] args) throws IOException {
		System.out.println("Main Method Started");
		File f=new File("C:\\Users\\saipa\\OneDrive\\Documents\\sai.txt");
		f.delete();
		
		File f1=new File("C:\\Users\\saipa\\OneDrive\\Documents","hello1.txt");
		f1.delete();
		
		
//		boolean isFileCreated=f1.createNewFile();
//		if(isFileCreated) {
//			System.out.println("File has been Created Successfully");
//			
//		}
//		else {
//			System.err.println("Something Went Wrong!!");
//		}
        System.out.println("Main Method Ended");
	}

}
