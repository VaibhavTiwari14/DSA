package SortingAlgo;

import static helper.SwapInArray.swap;

public class QuickSort implements SortingAlgorithms {

    @Override
    public void sort(int[] array) {
        partition(array, 0, array.length - 1);
    }

    private void partition(int[] array, int si, int ei) {
        if (si >= ei) return;

        int pivotIndex = findPivot(array, si, ei);
        partition(array, si, pivotIndex - 1);
        partition(array, pivotIndex + 1, ei);
    }

    private int findPivot(int[] array, int si, int ei) {
        int pivot = array[si];
        int i = si + 1;
        int j = ei;

        while (i <= j) {
            while (i <= ei && array[i] <= pivot) i++;
            while (j >= si && array[j] > pivot) j--;
            if (i < j) {
                swap(array, i, j);
            }
        }

        swap(array, si, j);
        return j;
    }
}
