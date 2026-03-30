package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaximumCombinationList {

	public static void main(String[] args) {
		int arr[]= {1,2,2,3,6,0,8,9,0,3,4,5,7};
		int target=11;
		Arrays.sort(arr);
		List<Integer> l=new ArrayList<>();
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				continue;
			}
			if(l.isEmpty()||l.get(l.size()-1)!=arr[i]) {
				l.add(arr[i]);
			}
		}
		List<List<Integer>> result=new ArrayList<>();
		for(int i=0;i<l.size();i++) {
			for(int j=i+1;j<l.size();j++) {
				if(l.get(i)+l.get(j)==target) {
					result.add(Arrays.asList(l.get(i),l.get(j)));
				}
			}
		}
		System.out.println(result);

	}

}
