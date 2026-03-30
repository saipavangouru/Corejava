package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AttendanceTracker {

	public static void main(String[] args) {
		List<String> records = Arrays.asList("STUDENT123-2025-12-18", "STUDENT123-2025-12-19", "STUDENT124-2025-12-18",
				"STUDENT124-2025-12-18", "STUDENT125-2025-12-20");
		List<String> studentIds = new ArrayList<>();
		List<List<String>> allDatesList = new ArrayList<>();
		List<Set<String>> uniqueDatesList = new ArrayList<>();
		for (String record : records) {
			String[] parts = record.split("-");
			String studentId = parts[0];
			String date = parts[1] + "-" + parts[2] + "-" + parts[3];
			int index = studentIds.indexOf(studentId);
			if (index == -1) {
				studentIds.add(studentId);
				List<String> allDates = new ArrayList<>();
				allDates.add(date);
				allDatesList.add(allDates);
				Set<String> uniqueDates = new HashSet<>();
				uniqueDates.add(date);
				uniqueDatesList.add(uniqueDates);
			} else {
				allDatesList.get(index).add(date);
				uniqueDatesList.get(index).add(date);
			}
		}
		System.out.println("Students with 100% Attendance:\n");
		for (int i = 0; i < studentIds.size(); i++) {
			int totalRecords = allDatesList.get(i).size();
			int uniqueRecords = uniqueDatesList.get(i).size();
			double percentage = ((double) uniqueRecords / totalRecords) * 100;
			if (percentage == 100) {
				System.out.println("Student ID: " + studentIds.get(i));
				System.out.println("Attendance Dates: " + allDatesList.get(i));
				System.out.println("Attendance Percentage: " + percentage + "%\n");
			}
		}

	}

}
