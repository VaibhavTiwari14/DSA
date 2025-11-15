package SortingAlgo;

import java.util.Arrays;

public class Solution {
    public static void main(String[] args) {
      int[] arr = {2,4,3,1,4,6,7,8,5,231,4,6,87,654,3};
      SortingAlgorithms algo = new QuickSort();
      algo.sort(arr);
      System.out.println(Arrays.toString(arr));
    }
}
