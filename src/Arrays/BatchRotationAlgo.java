package Arrays;

import java.util.Arrays;

import static helper.SwapInArray.swap;

public class BatchRotationAlgo {
    public static void rotateLeft(int[] array, int k){
        int n = array.length;
        k = k % n;
        swapper(array,0,k-1);
        swapper(array, k, n-1);
        swapper(array,0,n-1);
        System.out.println(Arrays.toString(array));
    }

    public static void rotateRight(int[] array, int k){
        int n = array.length;
        k = k % n;
        swapper(array,0,n-1);
        swapper(array, 0, k-1);
        swapper(array, k ,n-1);
        System.out.println(Arrays.toString(array));
    }

    private static void swapper(int[] array, int si , int ei){
        while(si < ei){
            swap(array,si++,ei--);
        }
    }
}
