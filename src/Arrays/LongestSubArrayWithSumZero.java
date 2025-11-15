package Arrays;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayWithSumZero {
    public static int find(int[] array){
        int max = 0, sum = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i = 0 ; i < array.length; i++){
            sum += array[i];
            if(map.containsKey(sum)){
                max = Math.max(max,i-map.get(sum));
            }
            map.putIfAbsent(sum, i);
        }
        return max;
    }
}
