package BinarySearch;

public class FindHowManyTimesArrayHasBeenRotated {
    public static int find(int[] arr){
        int si = 0, ei = arr.length-1;
        if(arr[si] <= arr[ei]) return 0;
        while (si <= ei){
            int mid = si + (ei-si)/2;
            if(mid < ei && arr[mid] > arr[mid+1]) return mid+1;
            if(mid > si && arr[mid] < arr[mid-1]) return mid;
            if(arr[si] <= arr[mid]) si = mid+1;
            else ei = mid-1;
        }
        return 0;
    }
}
