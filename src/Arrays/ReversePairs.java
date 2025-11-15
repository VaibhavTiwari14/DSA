package Arrays;

import java.util.ArrayList;
import java.util.List;

public class ReversePairs {
    public static int find(int[] array) {
        return mergeSortEnhanced(array, 0, array.length - 1);
    }

    private static int mergeSortEnhanced(int[] array, int si, int ei) {
        if (si >= ei) return 0;

        int mid = si + (ei - si) / 2;
        int count = 0;

        count += mergeSortEnhanced(array, si, mid);
        count += mergeSortEnhanced(array, mid + 1, ei);
        count += merge(array, si, mid, ei);

        return count;
    }

    private static int merge(int[] array, int si, int mid, int ei) {
        int count = 0;

        // Count reverse pairs
        int j = mid + 1;
        for (int i = si; i <= mid; i++) {
            while (j <= ei && array[i] > 2L * array[j]) { // 2L bcz of integer overflow problem
                j++;
            }
            count += (j - (mid + 1));
        }

        // Merge two sorted halves
        List<Integer> list = new ArrayList<>();
        int left = si, right = mid + 1;
        while (left <= mid && right <= ei) {
            if (array[left] <= array[right]) {
                list.add(array[left++]);
            } else {
                list.add(array[right++]);
            }
        }
        while (left <= mid) list.add(array[left++]);
        while (right <= ei) list.add(array[right++]);

        for (int k = si; k <= ei; k++) {
            array[k] = list.get(k - si);
        }

        return count;
    }
}
