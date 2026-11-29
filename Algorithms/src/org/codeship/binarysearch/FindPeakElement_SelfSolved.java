package org.codeship.binarysearch;

public class FindPeakElement_SelfSolved {

	// TC: O(logn)
	// SC: O(1)
	public int findPeakElement(int[] arr) {
		int n = arr.length;
		int low = 1, high = n - 2;
		// edge cases
		if (n == 1) {
			return 0;
		}

		if (arr[0] > arr[1]) {
			return 0;
		}

		if (arr[n - 2] < arr[n - 1]) {
			return n - 1;
		}

		while (low <= high) {
			int mid = (low + high) / 2;

			if (arr[mid - 1] < arr[mid] && arr[mid] > arr[mid + 1]) {
				return mid;
			}
			if (arr[mid - 1] <= arr[mid]) {
				if (arr[mid] < arr[mid + 1]) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			} else if (arr[mid - 1] >= arr[mid]) {
				if (arr[mid] > arr[mid + 1]) {
					high = mid - 1;
				} else {
					low = mid + 1;
				}
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
