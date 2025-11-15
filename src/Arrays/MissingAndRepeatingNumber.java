package Arrays;

import static helper.SwapInArray.swap;

public class MissingAndRepeatingNumber {

    // Find missing number in [0,n]
    public static int missing(int[] array) {
        int i = 0;
        while (i < array.length) {
            int n = array[i];
            if (n < array.length && array[i] != array[n]) {
                swap(array, i, n);
            } else {
                i++;
            }
        }
        for (int j = 0; j < array.length; j++) {
            if (array[j] != j) return j;
        }
        return array.length;
    }

    // Find repeating number in [1,n]
    public static int repeatingNumber(int[] array) {
        int i = 0;
        while (i < array.length) {
            int n = array[i];
            if (n != array[n - 1]) {
                swap(array, i, n - 1);
            } else {
                i++;
            }
        }
        for (int j = 0; j < array.length; j++) {
            if (array[j] != j + 1) return array[j];
        }
        return -1;
    }
}
