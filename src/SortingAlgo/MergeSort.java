package SortingAlgo;

import java.util.ArrayList;
import java.util.List;

public class MergeSort implements SortingAlgorithms {
    @Override
    public void sort(int[] array) {
            sort(array,0, array.length-1);
    }

    private void sort(int[] array, int si , int ei){
        if(si <  ei) {
             int mid = si + (ei-si)/2;
             sort(array,si , mid);
             sort(array, mid+1,  ei);
             merge(array, si , mid , ei);
        }
    }

    private void merge(int[] array, int si, int mid, int ei) {
        List<Integer> list = new ArrayList<>();
        int i = si , j = mid+1;
        while(i <= mid && j <= ei){
            if(array[i] > array[j]){
                list.add(array[j++]);
            }else{
                list.add(array[i++]);
            }
        }
        while(i <= mid){
            list.add(array[i++]);
        }
        while(j <= ei){
            list.add(array[j++]);
        }
        for(int num : list){
            array[si++] = num;
        }
    }
}
