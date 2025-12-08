package BinarySearch;

public class SearchInRotatedSortedArray2 {
    public static int find(int[] array, int target){
        int start = 0 , end = array.length-1;
        while (start <= end){
            int mid = start + (end - start)/2;
            if (array[mid] == target) return mid;
            while (array[start] == array[mid] && array[mid] == array[end]){
                start++;
                end--;
            }
            if (array[start] <= array[mid]){
                if (array[start] <= target && target < array[mid]) end = mid -1;
                else start = mid + 1;
            }else{
                if (array[mid] < target && target <= array[end]) start = mid +1;
                else end = mid -1;
            }
        }
        return -1;
    }
}
