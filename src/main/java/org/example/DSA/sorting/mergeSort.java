package org.example.DSA.sorting;

import java.util.ArrayList;
import java.util.List;

import org.example.DSA.sorting.dsaUtils.utils;

public class mergeSort {
	public static void main(String[] args) {
		System.out.println("mergeSort.main()");
		List alist = utils.getList();

		sort(alist);

		System.out.println(alist);

	}

	private static void sort(List alist) {
		sort(alist, 0, alist.size());
	}

	private static void sort(List alist, int start, int end) {
		if (start - end < 2) {
			return;
		}

		int mid = (start + end) / 2;

		sort(alist, mid, end);
		sort(alist, start, mid);
		mergeMe(alist, start, mid, end);
	}

	private static void mergeMe(List alist, int start, int mid, int end) {
		int fp = start, sp = mid;
		List temp = new ArrayList<>(end - start);
		while (fp < mid || sp < end) {
			if (fp < mid) {

			}
			if (sp < end) {
			}

			Object right = alist.get(fp);
			Object left = alist.get(sp);
		}
	}
}
