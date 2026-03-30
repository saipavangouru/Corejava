package co.java;

import java.util.Scanner;

public class User1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter User Id:");
		int Uid=sc.nextInt();
		System.out.println("Enter User Password:");
		String pass=sc.next();
		User u=new User(); 
		u.setId(Uid);
		u.setPassword(pass);
		
		User u1=new User();
		u1.setId(Uid);
		u1.setPassword(pass);
		
		User arr[]= {u,u1};
		for(int i=0;i<arr.length;i++) {
			if(arr[i].getPassword()==pass) {
					System.out.println("Successful");
				}
				else {
					System.out.println("Invalid");
				}
			}
		sc.close();	
		}
		
		


	}


