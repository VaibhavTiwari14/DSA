package SortingAlgo;

//Idea => get the minimum and swap it


import static helper.SwapInArray.swap;

public class SelectionSort implements SortingAlgorithms{
    @Override
    public void sort(int[] array) {
        for(int i = 0 ; i < array.length ; i++){
            int minIndex = i;
            for(int j = i+1 ; j < array.length ; j++){
                if(array[minIndex] > array[j]){
                    minIndex = j;
                }
            }
            if(minIndex != i){
                swap(array,minIndex,i);
            }
        }
    }
}


