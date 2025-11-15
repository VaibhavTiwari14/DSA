package Arrays;

import java.util.ArrayList;
import java.util.List;

// Inversions :  i < j && arr[i] > arr[j];

public class CountInversions {
    public static int count(int[] array) {
        return mergeSort(array, 0, array.length - 1);
    }
    private static int mergeSort(int[] array, int si, int ei) {
        if (si >= ei) return 0;
        int mid = si + (ei - si) / 2;
        int count = 0;
        count += mergeSort(array, si, mid);
        count += mergeSort(array, mid + 1, ei);
        count += merge(array, si, mid, ei);
        return count;
    }
    private static int merge(int[] array, int si, int mid, int ei) {
        List<Integer> list = new ArrayList<>();
        int i = si, j = mid + 1;
        int count = 0;
        while (i <= mid && j <= ei) {
            if (array[i] <= array[j]) {
                list.add(array[i++]);
            } else {
                list.add(array[j++]);
                count += (mid - i + 1);
            }
        }
        while (i <= mid) list.add(array[i++]);
        while (j <= ei) list.add(array[j++]);
        for (int k = si; k <= ei; k++) {
            array[k] = list.get(k - si);
        }
        return count;
    }
}
