package BinarySearch;

public class FloorAndCeilOfX {
    public static int[] find(int[] array, int x) {
        int low = 0, high = array.length - 1;
        int floor = -1, ceil = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == x) {
                return new int[]{x, x};
            } else if (array[mid] > x) {
                ceil = array[mid];
                high = mid - 1;
            } else {
                floor = array[mid];
                low = mid + 1;
            }
        }
        return new int[]{floor, ceil};
    }
}
