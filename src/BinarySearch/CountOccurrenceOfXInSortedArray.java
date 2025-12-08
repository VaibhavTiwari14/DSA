package BinarySearch;

public class CountOccurrenceOfXInSortedArray {
    public static int find(int[] array, int k){
        int first = findFirst(array,k);
        if (first == -1) return 0;
        int second = findSecond(array, k);
        return (second - first +1);
    }
    private static int findFirst(int[] array, int k){
        int low = 0, high = array.length-1;
        while (low <= high){
            int mid = low + (high-low)/2;
            if (array[mid] >= k) high = mid -1;
            else low = mid +1;
        }
        return (low >= array.length || array[low] != k) ? -1 : low;
    }
    private static int findSecond(int[] array, int k){
        int low = 0, high = array.length-1;
        while (low <= high){
            int mid = low + (high-low)/2;
            if (array[mid] > k) high = mid -1;
            else low = mid +1;
        }
        return (high < 0 || array[high] != k) ? -1 : high;
    }
}
