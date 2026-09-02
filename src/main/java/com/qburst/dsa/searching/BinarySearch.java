package com.qburst.dsa.searching;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 6, 8, 23, 25, 45, 56, 65};
        int x = 8;

        int res = binarySearch(arr, x);

        if (res == -1) {
            System.out.println("Element not found!");
        } else {
            System.out.println("Element found at Index: " + res);
        }
    }

    static int binarySearch(int[] arr, int x) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == x) {
                return mid;
            } else if (arr[mid] < x) { // x = 65
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }
}
