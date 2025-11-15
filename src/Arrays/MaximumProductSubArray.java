package Arrays;

// getting all the prefix and suffix bcz it covers all the corner cases -ve's, +ve's, zero;

public class MaximumProductSubArray {
    public static int find(int[] array) {
        int result = Integer.MIN_VALUE, prefix = 1, suffix = 1, n = array.length;
        for (int i = 0; i < n; i++) {
            prefix = array[i] == 0 ? 1 : prefix*array[i];
            suffix = array[n-1-i] == 0 ? 1 : suffix*array[n-1-i];
            result = Math.max(prefix, suffix);
        }
        return result;
    }
}
