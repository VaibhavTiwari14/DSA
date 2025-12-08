package BinarySearch;

public class SimpleBinarySearch {
    public static int find(int[] array, int target){
        int si = 0, ei = array.length-1;
        while (si <= ei){
            int mid = (si + ei)/2;
            if(array[mid] == target) return mid;
            else if (array[mid] < target) si = mid +1;
            else ei = mid-1;
        }
        return -1;
    }
}
