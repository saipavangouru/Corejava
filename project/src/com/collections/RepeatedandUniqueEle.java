package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RepeatedandUniqueEle {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1, 2, 2, 3, 4, 5, 3, 6, 7, 2);
		List<Integer> duplicate = new ArrayList<>();
		List<Integer> unique = new ArrayList<>();
		List<Integer> mostRepeated = new ArrayList<>();
		int maxCount = 0;
		for (int i = 0; i < l.size(); i++) {
			int count = 0;
			for (int j = i + 1; j < l.size(); j++) {
//				if(!duplicate.contains(l.get(i))&&l.get(i).equals(l.get(j))) {
//					duplicate.add(l.get(i));
//				}
				if (l.get(i).equals(l.get(j))) {
					count++;
				}
			}
			if (count == 1) {
				duplicate.add(l.get(i));
			}
		}
		for (int i = 0; i < l.size(); i++) {
			int count = 0;
			for (int j = 0; j < l.size(); j++) {
				if (l.get(i).equals(l.get(j))) {
					count++;
				}
			}
			if (count == 1) {
				unique.add(l.get(i));
			}
		}
		for (int i = 0; i < l.size(); i++) {
			int count = 0;
			for (int j = i + 1; j < l.size(); j++) {
				if (l.get(i).equals(l.get(j))) {
					count++;
				}
			}
			if (count > maxCount) {
				maxCount = count;
				mostRepeated.add(l.get(i));
			}
		}

		System.out.println(duplicate);
		System.out.println(unique);
		System.out.println(mostRepeated);

	}

}
