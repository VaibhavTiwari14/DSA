package Arrays;

import java.util.HashMap;
import java.util.Map;

public class CountSubArraySumEqualsK {
    public static int find(int[] array, int k) {
        int count = 0, currSum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int num : array) {
            currSum += num;
            if (map.containsKey(currSum - k)) {
                count += map.get(currSum - k);
            }
            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }
        return count;
    }
}
