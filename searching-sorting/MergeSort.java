/**
 * Merge Sort
 *
 * Problem: Sort an array using the divide-and-conquer merge sort algorithm.
 *
 * Approach: Split the array in half, sort each half recursively, then merge the two sorted halves.
 *
 * Time Complexity:  O(n log n)
 * Space Complexity: O(n)
 */
import java.util.*;
public class MergeSort {
    public static void mergeSort(int[] a, int l, int r) {
        if (l >= r) return;
        int mid = l + (r - l) / 2;
        mergeSort(a, l, mid); mergeSort(a, mid + 1, r);
        merge(a, l, mid, r);
    }
    private static void merge(int[] a, int l, int mid, int r) {
        int[] tmp = Arrays.copyOfRange(a, l, r + 1);
        int i = 0, j = mid - l + 1, k = l;
        while (i <= mid - l && j < tmp.length) a[k++] = tmp[i] <= tmp[j] ? tmp[i++] : tmp[j++];
        while (i <= mid - l) a[k++] = tmp[i++];
        while (j < tmp.length) a[k++] = tmp[j++];
    }
    public static void main(String[] args) {
        int[] a = {5,2,9,1,7,3}; mergeSort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a)); // [1, 2, 3, 5, 7, 9]
    }
}
