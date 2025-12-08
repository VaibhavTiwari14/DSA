package BinarySearch;

public class SingleElementInSortedArray {
    public static int find(int[] arr) {
        int n = arr.length;
        if (n == 1) return arr[0];
        if (arr[0] != arr[1]) return arr[0];
        if (arr[n - 1] != arr[n - 2]) return arr[n - 1];
        int si = 1, ei = n - 2;
        while (si <= ei) {
            int mid = si + (ei - si) / 2;
            // If unique element found
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                return arr[mid];
            }
            // Elimination Logic
            // If we are in the "Left Half" (Valid Pair Pattern)
            // Valid Pattern: (Even Index == Next Odd) OR (Odd Index == Prev Even)
            if ((mid % 2 == 1 && arr[mid] == arr[mid - 1]) ||
                    (mid % 2 == 0 && arr[mid] == arr[mid + 1])) {

                // We are on the left side, so the single element is to the right
                si = mid + 1;

            } else {
                // We are on the right side, single element is to the left
                ei = mid - 1;
            }
        }
        return -1; // Should never reach here if input is valid
    }

    public static void main(String[] args) {
        System.out.println(find(new int[]{1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6})); // Output: 4
        System.out.println(find(new int[]{1, 1, 2, 3, 3})); // Output: 2
    }
}