package Arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int find(int[] array) {
        Set<Integer> set = new HashSet<>();
        for(int i : array){
            set.add(i);
        }
        int max = 0;
        for(int i : set){
            if(!set.contains(i-1)){
                int count= 1;
                while(set.contains(++i)) count++;
                max = Math.max(max,count);
            }
        }
        return max;
    }
}
