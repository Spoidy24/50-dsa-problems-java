/**
 * Quick Sort
 *
 * Problem: Sort an array using the divide-and-conquer quick sort algorithm.
 *
 * Approach: Pick a pivot, partition smaller elements to its left and larger to its right, then recurse.
 *
 * Time Complexity:  O(n log n) average, O(n^2) worst
 * Space Complexity: O(log n) average stack
 */
import java.util.*;
public class QuickSort {
    public static void quickSort(int[] a, int l, int r) {
        if (l >= r) return;
        int p = partition(a, l, r);
        quickSort(a, l, p - 1); quickSort(a, p + 1, r);
    }
    private static int partition(int[] a, int l, int r) {
        int pivot = a[r], i = l;
        for (int j = l; j < r; j++) if (a[j] < pivot) swap(a, i++, j);
        swap(a, i, r);
        return i;
    }
    private static void swap(int[] a, int i, int j) { int t=a[i]; a[i]=a[j]; a[j]=t; }
    public static void main(String[] args) {
        int[] a = {10,7,8,9,1,5}; quickSort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a)); // [1, 5, 7, 8, 9, 10]
    }
}
