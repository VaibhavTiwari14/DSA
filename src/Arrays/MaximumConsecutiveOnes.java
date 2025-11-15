package Arrays;

public class MaximumConsecutiveOnes {
    public static int find(int[] array) {
        if (array == null || array.length == 0) return 0;

        int max = 0, count = 0;
        for (int num : array) {
            if (num == 1) {
                count++;
                max = Math.max(max, count);
            } else {
                count = 0;
            }
        }
        return max;
    }
}
