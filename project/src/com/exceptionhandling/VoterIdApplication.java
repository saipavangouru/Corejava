package com.exceptionhandling;

import java.util.Scanner;
import java.util.InputMismatchException;
//Custom Exceptions
class InvalidGenderException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidGenderException(String message) {
		super(message);
	}
}

class InvalidInputException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidInputException(String message) {
		super(message);
	}
}

class InvalidAgeException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidAgeException(String message) {
		super(message);
	}
}

public class VoterIdApplication {
	public static void validateGender(char gender) throws InvalidGenderException {
		if (!(gender == 'M' || gender == 'F')) {
			throw new InvalidGenderException("Invalid Gender! Please Enter 'M' for Male or 'F' for Female.");
		}

	}

	public static void validateAge(int age) throws InvalidInputException, InvalidAgeException {
		if (age < 0 || age > 120) {
			throw new InvalidInputException("Invalid Age Entered.Please Enter a Valid Age Between 0 and 120.");

		}
		if (age < 18) {
			throw new InvalidAgeException("People with above 17 years are Eligible.");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter Voter Name:");
			String name = sc.nextLine();
			System.out.println("Enter Gender (M/F):");
			char gender = sc.next().charAt(0);
			validateGender(gender);
			System.out.println("Enter Age:");
			int age = sc.nextInt();//May throw InputMismatchException
			validateAge(age);
			System.out.println("Application Successfully Captured for" + name);
		} catch (InputMismatchException e) {
			System.out.println("Invalid input! Please enter numbers only for Age");
		} catch (InvalidGenderException | InvalidInputException | InvalidAgeException e) {
			System.out.println(e.getMessage());

		} finally {
			System.out.println("Thank You!");
		}
		sc.close();

	}

}
