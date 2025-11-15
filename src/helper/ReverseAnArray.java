package helper;

import static helper.SwapInArray.swap;

public class ReverseAnArray {
    public static void reverse(int[] array, int start, int end ){
        while(start < end){
            swap(array, start++, end--);
        }
    }

    public static void reverse(int[] array, int start){
        int end = array.length-1;
        while(start < end){
            swap(array, start++, end--);
        }
    }

    public static void reverse(int[] array){
        int end = array.length-1;
        int start = 0;
        while(start < end){
            swap(array, start++, end--);
        }
    }
}
