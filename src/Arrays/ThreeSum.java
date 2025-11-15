package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static List<List<Integer>> find(int[] array){
        Arrays.sort(array);
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < array.length-2; i++) {
            if(i > 0 && array[i] == array[i-1]) continue;
            int j = i+1, k = array.length-1;
            while (j < k){
                int sum = (array[j] + array[k] + array[i]);
                if(sum > 0) k--;
                else if (sum < 0) j++;
                else{
                    ans.add(List.of(array[i],array[j],array[k]));
                    while (j < k && array[j+1] == array[j]) j++;
                    j++;
                    while (j < k && array[k-1] == array[k]) k--;
                    k--;
                }
            }
        }
        return ans;
    }
}
