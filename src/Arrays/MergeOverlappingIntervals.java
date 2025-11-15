package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeOverlappingIntervals {
    public static List<List<Integer>> merge(int[][] array) {
        Arrays.sort(array, Comparator.comparingInt(a -> a[0]));

        List<List<Integer>> ans = new ArrayList<>();
        int start = array[0][0];
        int end = array[0][1];

        for (int i = 1; i < array.length; i++) {
            if (array[i][0] <= end) {
                end = Math.max(end, array[i][1]);
            } else {
                ans.add(Arrays.asList(start, end));
                start = array[i][0];
                end = array[i][1];
            }
        }

        ans.add(Arrays.asList(start, end));

        return ans;
    }
}
