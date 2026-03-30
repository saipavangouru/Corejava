package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LongestSequenceNums {

	public static void main(String[] args) {
		int arr[] = { 10, 22, 23, 22, 11, 12, 12, 14, 17, 1, 2 };
		Set<Integer> s = new HashSet<>();
		for (int a : arr) {
			s.add(a);
		}

		List<Integer> l = new ArrayList<>(s);
		Collections.sort(l);
		
		int start=0,maxLen=1;
		int curstart=0,curLen=1;
		for(int i=1;i<l.size();i++) {
			if(l.get(i)==l.get(i-1)+1) {
				curLen++;
			}
			else {
				if(curLen>maxLen) {
					maxLen=curLen;
					start=curstart;
				}
				curstart=i;
				curLen=1;
			}
		}
		if(curLen>maxLen) {
			maxLen=curLen;
			start=curstart;
		}
		List<Integer> result=new ArrayList<>();
		int begin=l.get(start);
		int end=begin+maxLen-1;
		for(int i=begin;i<=end;i++) {
			result.add(i);
		}
		System.out.println(result);

	}

}
