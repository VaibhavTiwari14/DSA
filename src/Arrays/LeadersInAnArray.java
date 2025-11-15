package Arrays;

import java.util.ArrayList;
import java.util.List;

public class LeadersInAnArray {
    public static List<Integer> find(int[] array){
        int maxTillNow = Integer.MIN_VALUE;
        List<Integer> ans = new ArrayList<>();
        for (int i = array.length-1 ; i >= 0 ; i--) {
            if(array[i] > maxTillNow){
                ans.add(array[i]);
                maxTillNow = array[i];
            }
        }
        return ans.reversed();
    }
}
