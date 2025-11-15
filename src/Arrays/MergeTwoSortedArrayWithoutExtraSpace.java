package Arrays;

import java.util.Arrays;

public class MergeTwoSortedArrayWithoutExtraSpace {
    public static void merge(int[] arr, int[] brr){
        int n = arr.length;
        int m = brr.length;
        int gap = (n+m)/2 + (n+m)%2;
        while(gap > 0){
            int left = 0 ;
            int right = left + gap;
            while(right < n + m){
                if(left < n && right >= n){
                    swapIfGreater(arr,brr,left,right-n);
                }else if(left > n){
                    swapIfGreater(brr,brr,left-n,right-n);
                }else if(left < n){
                    swapIfGreater(arr,arr,left,right);
                }
                left++;
                right++;
            }
            if (gap == 1) break;
            gap = gap/2 + gap%2;
        }
    }
    private static void swapIfGreater(int[] arr,int[] brr, int i,  int j){
        if(arr[i] > brr[j]){
            arr[i] = arr[i] ^ brr[j];
            brr[j] = arr[i] ^ brr[j];
            arr[i] = arr[i] ^ brr[j];
        }
    }
}
