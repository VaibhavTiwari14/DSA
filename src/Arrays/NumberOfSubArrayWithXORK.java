package Arrays;

import java.util.HashMap;
import java.util.Map;

public class NumberOfSubArrayWithXORK {
    public static int find(int[] array, int k){
        int count = 0, X = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i : array){
            X ^= i;
            if(map.containsKey(X^k)) {
                count += map.get(X^k);
            }
            map.put(X, map.getOrDefault(X, 0)+1);
        }
        return count;
    }
}
