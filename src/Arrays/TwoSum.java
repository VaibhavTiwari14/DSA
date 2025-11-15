package Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static int[] findSum(int[] array, int target){
        if(array == null || array.length == 0) return new int[]{};
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            if(map.containsKey(target-array[i])){
                return new int[]{map.get(target-array[i]), i};
            }
            map.put(array[i], i);
        }
        return new int[]{};
    }
}
