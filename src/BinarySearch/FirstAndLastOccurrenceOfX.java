package BinarySearch;

public class FirstAndLastOccurrenceOfX {
    public static int[] find(int[] array, int x) {
        int first = findFirst(array, x);
        if (first == -1) return new int[]{-1, -1};
        int second = findLast(array, x);
        return new int[]{first, second};
    }

    private static int findFirst(int[] array, int k) {
        int low = 0, high = array.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] >= k) {
                if (array[mid] == k) ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    private static int findLast(int[] array, int k) {
        int low = 0, high = array.length - 1;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] <= k) {
                if (array[mid] == k) ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
}
