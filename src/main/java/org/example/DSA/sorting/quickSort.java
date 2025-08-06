package org.example.DSA.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

import org.example.DSA.sorting.dsaUtils.utils;

public class quickSort {
	public static void main(String[] args) {
		System.out.println("quickSort.main()");
		int[] arr = utils.getArr();

		for (int i : arr) {
			System.out.print(i+" ,");
		}
		System.out.println();
		sort(arr);
		for (int i : arr) {
			System.out.print(i+" ,");
		}
	}

	private static void sort(int[] arr) {
		sort(arr, 0, arr.length);
	}

	private static void sort(int[] arr, int start, int end) {
		if (end - start < 2) {
			return; // Base case: if the array has one or no elements, it's already sorted
		}

		int pivotIndex = partition(arr, start, end);
		sort(arr, start, pivotIndex);
		sort(arr, pivotIndex + 1, end); // skip for the pivot it self

	}

	private static int partition(int[] input, int start, int end) {
		int pivot = input[end-1], j = start, i = j - 1;
		int tmp;

		while (j < end) {
			while (input[j] > pivot) {
				j++;
			}
			tmp = input[j];
			input[j] = input[++i];
			input[i] = tmp;
			j++;
		}

//		tmp = input[--j];
//		input[j] = input[++i];
//		input[i] = tmp;
//		input[i] = pivot;
		assert pivot == input[i];
		return i;
	}
}
