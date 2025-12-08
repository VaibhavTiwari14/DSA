package BinarySearch;

public class UpperBoundOfX {
    public static int find(int[] array, int target) {
        int si = 0, ei = array.length - 1;
        int ans = array.length;
        while (si <= ei) {
            int mid = si + (ei - si) / 2;
            if (array[mid] > target) {
                ans = mid;
                ei = mid - 1;
            } else {
                si = mid + 1;
            }
        }
        return ans;
    }
}
