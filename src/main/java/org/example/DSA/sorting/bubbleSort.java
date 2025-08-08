package org.example.DSA.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.example.DSA.sorting.dsaUtils.utils;

public class bubbleSort {
	public static void main(String[] args) {

		ArrayList<Object> aList = new ArrayList<>();
		aList.addAll(Arrays.asList(1, 2, 1, 14, 5, 56, 62, 3, 3, 2, 4, 3));

		System.out.println(aList);
	}

	public static void sort(ArrayList<Integer> l) {
		for (int sortedIndex = l.size() - 1; sortedIndex > 0; sortedIndex--) {
			for (int i = 1; i < sortedIndex; i++) {
				if (l.get(i - 1) > l.get(i)) {
					utils.Swap(l.get(i - 1), l.get(i));
				}
			}
		}
	}

}
