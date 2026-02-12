package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class Test16 {
	public static int[] twoSum(int[] nums, int target) {
		List<Integer> l = new ArrayList<>();
		int[] sum = new int[0];
		int n = 0;
		int n1 = 0;

		int count = 0;
		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[i] + nums[j] == target) {
					n = i;
					n1 = j;
					count++;
					break;
				}

			}
		}
		sum=new int[count+1];
		sum[0]=n;
		sum[1]=n1;
		return sum;

	}

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int target = 9;
		int[] o = twoSum(a, target);
		for (Object e : o) {
			System.out.println(e);
		}

	}
}
