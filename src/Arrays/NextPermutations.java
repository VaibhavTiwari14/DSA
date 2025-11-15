package Arrays;

import static helper.ReverseAnArray.reverse;
import static helper.SwapInArray.swap;

public class NextPermutations {
    public static void find(int[] array){
        int i = array.length - 2;
        while (i >= 0 && array[i] >= array[i+1]) {
            i--;
        }
        if (i >= 0) {
            int j = array.length - 1;
            while (array[j] <= array[i]) {
                j--;
            }
            swap(array, i, j);
        }
        reverse(array, i+1);
    }
}
