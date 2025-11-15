package Arrays;

import static helper.SwapInArray.swap;

// Dutch National Flag Algorithm - DNF Algo array[mid] is important here based on its value

public class Sort012 {
    public static void sort(int[] array){
        if(array == null || array.length == 0) return;
        int i = 0 , j = 0 , k = array.length-1;
        while(j <= k){
            if(array[j] == 1) j++;
            else if(array[j] == 0) swap(array,j++,i++);
            else swap(array,j,k--);
        }
    }
}
