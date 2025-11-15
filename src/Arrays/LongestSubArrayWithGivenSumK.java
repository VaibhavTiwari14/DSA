package Arrays;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayWithGivenSumK {
    public static int findWithPositive(int[] array, int k){
        int i = 0,sum = 0, max = 0;
        for (int j = 0; j < array.length; j++) {
            sum += array[j];
            if(sum == k){
                max = Math.max(max, j-i+1);
            }else if(sum > k){
                sum -= array[i++];
            }
        }
        return max;
    }
    public static int find(int k, int[] array){
        int sum = 0, max = 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < array.length ; i++){
            sum += array[i];
            if(sum == k){
                max = Math.max(max,i + 1);
            }
            if(map.containsKey(sum-k)){
                   max = Math.max(max, i-map.get(sum-k));
            }
            map.putIfAbsent(sum, i);
        }
        return max;
    }
}
