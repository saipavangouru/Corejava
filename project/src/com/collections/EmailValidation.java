package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EmailValidation {

	public static void main(String[] args) {
		List<String> emails = Arrays.asList("abc@gmail.com", "edf@gmail.com", "abc@gmail.com", "ghi12gmail.com",
				"ukl56@gmailcom", "xyz@gmail.com");
		List<String> wrongEmails = new ArrayList<>();
		List<String> uniqueEmails = new ArrayList<>();
		Set<String> seen = new HashSet<>();
		Set<String> duplicates = new HashSet<>();
		// String emailRegex="^[a-zA-Z0-9._%+-]+@gmail\\.com$";
		// Pattern pattern=Pattern.compile(emailRegex);
		for (String email : emails) {
			// Matcher matcher=pattern.matcher(email);
			// if (!matcher.matches()) {
			if (!isValidEmail(email)) {
				wrongEmails.add(email);
			} else {
				if (!seen.add(email)) {
					duplicates.add(email);
				}
			}
		}
		for (String email : seen) {
			if (!duplicates.contains(email)) {
				uniqueEmails.add(email);
			}
		}
		System.out.println("Wrong Emails: " + wrongEmails);
		System.out.println("Duplicates: " + duplicates);
		System.out.println("Unique Emails: " + uniqueEmails);

	}

	static boolean isValidEmail(String email) {
		if (!email.endsWith("@gmail.com")) {
			return false;
		}
		int index = email.indexOf('@');
		if (index == -1 || index != email.lastIndexOf('@')) {
			return false;
		}
		if (index == 0) {
			return false;
		}
		return true;
	}
}
