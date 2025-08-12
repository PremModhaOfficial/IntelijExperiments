
package org.example.DSA.sorting.AsumptionBased;

import org.example.DSA.sorting.dsaUtils.utils;

public class counting {

	public static void main(String[] args) {

		int minRange = 1, maxRange = 14, size = 10;
		int[] input = utils.getArr(minRange, maxRange, size);
		sort(input, minRange, maxRange);
		utils.print(input);

	}

	private static void sort(int[] input, int min, int max) {
		int[] counter = new int[max - min + 1];
		for (int i = 0; i < input.length; i++) {
			counter[input[i] - min]++;
		}
		int index = 0;
		for (int i = 0; i < counter.length; i++) {
			while (counter[i] > 0) {
				input[index++] = i + min;
				counter[i]--;
			}
		}
	}
}