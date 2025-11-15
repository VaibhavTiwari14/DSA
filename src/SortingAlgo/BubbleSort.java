package SortingAlgo;

import static helper.SwapInArray.swap;


//idea => do adjacent swaps if order is wrong

public class BubbleSort implements SortingAlgorithms{
    @Override
    public void sort(int[] array) {
        for (int i = 0; i < array.length; i++) {
            boolean hasSwapped = false;
            for(int j = 1 ; j < array.length-i ; j++){
                if(array[j] < array[j-1]){
                    swap(array,j,j-1);
                    hasSwapped = true;
                }
            }
            if(!hasSwapped){
                break;
            }
        }
    }
}
