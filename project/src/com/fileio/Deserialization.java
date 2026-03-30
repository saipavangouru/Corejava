package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis=new FileInputStream("C:\\Users\\saipa\\OneDrive\\Documents\\sai1.ser");
		ObjectInputStream ois=new ObjectInputStream(fis); 
		Employee e1=(Employee)ois.readObject();
		System.out.println(e1.username);
		System.out.println(e1.password);
		ois.close();
		fis.close();

	}

}

