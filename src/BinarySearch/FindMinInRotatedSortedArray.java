package BinarySearch;

public class FindMinInRotatedSortedArray {

    public static int findRotationCount(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        // If the array is not rotated at all (already sorted)
        if (arr[low] <= arr[high]) {
            return 0;
        }

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Case 1: mid is larger than mid+1.
            // The "drop" happens immediately after mid.
            // Example: [7, -12] -> mid is 7. 7 > -12. Pivot is mid+1.
            if (mid < high && arr[mid] > arr[mid + 1]) {
                return mid + 1;
            }

            // Case 2: mid is smaller than mid-1.
            // The "drop" happened at mid.
            // Example: [7, -12] -> if mid was -12.
            if (mid > low && arr[mid] < arr[mid - 1]) {
                return mid;
            }

            // Case 3: Decide which half to choose
            // If arr[low] <= arr[mid], the left side is sorted,
            // so the pivot must be on the right.
            if (arr[low] <= arr[mid]) {
                low = mid + 1;
            } else {
                // Otherwise, the pivot is on the left.
                high = mid - 1;
            }
        }
        return 0;
    }
}