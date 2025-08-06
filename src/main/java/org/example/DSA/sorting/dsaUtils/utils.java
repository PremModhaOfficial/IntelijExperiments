
package org.example.DSA.sorting.dsaUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class utils {
	public static void Swap(Object one, Object two) {
		Object tmp = one;
		one = two;
		two = tmp;
	}

	public static void Swap(List l, int a, int b) {
		// Object tmp = one;
		// one = two;
		// two = tmp;
	}

	public static int[] getArr(int minRange, int maxRange, int size) {
		int[] a = new int[size];
		for (int i = 0; i < size; i++) {
			a[i] = (int) (Math.random() * (maxRange - minRange) + minRange);
		}
		print(a);
		return a;
	}

	public static void print(int[] a) {
		for (int i : a) {
			System.out.print(i+" ");
		}
		System.out.println();
	}

	public static int[] getArr() {
		int[] a = new int[] { 1, 5, 7, 0, 13, 5, 76, 989 };
		for (int i : a) {
			System.out.print(i);
		}
		System.out.println();
		return a;
	}

	public static List getList() {
		ArrayList<Object> aList = new ArrayList<>();
		aList.addAll(Arrays.asList(1, 2, 1, 14, 5, 56, 62, 3, 3, 2, 4, 3));

		// System.out.println(aList);

		return aList;
	}
}
