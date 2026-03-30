package com.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class SlidingWindowMaximum {

	public static void main(String[] args) {
		int[] arr = { 1, 3, -1, -3, 5, 3, 6, 7 };
		int k = 3;

		List<Integer> result = maxSlidingWindow(arr, k);
		System.out.println(result);
	}

	public static List<Integer> maxSlidingWindow(int[] nums, int k) {
		List<Integer> output = new ArrayList<>();
		Deque<Integer> dq = new ArrayDeque<>();

		for (int i = 0; i < nums.length; i++) {

			// 1. Remove elements out of window
			if (!dq.isEmpty() && dq.peekFirst() == i - k) {
				dq.pollFirst();
			}

			// 2. Remove smaller elements from back
			while (!dq.isEmpty() && nums[dq.peekLast()] < nums[i]) {
				dq.pollLast();
			}

			// 3. Add current index
			dq.offerLast(i);

			// 4. Add max to output
			if (i >= k - 1) {
				output.add(nums[dq.peekFirst()]);
			}
		}
		return output;
	}

}
