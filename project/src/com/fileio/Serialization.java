package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String username="Sai";
	transient String password="sai@2003";
}

public class Serialization {

	public static void main(String[] args) throws IOException {
		System.out.println("Main Method Started");
		Employee e=new Employee();
		FileOutputStream fos=new FileOutputStream("C:\\Users\\saipa\\OneDrive\\Documents\\sai1.ser");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(e);
		oos.close();
		fos.close();
		System.out.println("Main Method Ended");

	}

}
