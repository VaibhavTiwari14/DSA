package Arrays;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class MajorityElementNBy3 {
    // Brute force using frequency map
    public static synchronized List<Integer> bruteForceFind(CopyOnWriteArrayList<Integer> array) {
        List<Integer> ans = new ArrayList<>();
        int n = array.size();
        int min = (n / 3) + 1;
        Map<Integer, Integer> map = new HashMap<>();

        // Count frequencies
        for (int i : array) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        // Collect elements appearing >= min times
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() >= min) {
                ans.add(entry.getKey());
            }
        }

        // Sort results for consistency
        ans.sort(Integer::compare);
        return ans;
    }

    // Optimal Boyer–Moore Majority Vote (n/3 version)
    public static synchronized List<Integer> optimalFind(CopyOnWriteArrayList<Integer> array) {
        int el1 = 0, el2 = 0, count1 = 0, count2 = 0;

        // Step 1: Find candidates
        for (int num : array) {
            if (num == el1) {
                count1++;
            } else if (num == el2) {
                count2++;
            } else if (count1 == 0) {
                el1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                el2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Step 2: Verify candidates
        count1 = 0;
        count2 = 0;
        for (int num : array) {
            if (num == el1) count1++;
            else if (num == el2) count2++;
        }

        int min = (array.size() / 3) + 1;
        List<Integer> ans = new ArrayList<>();
        if (count1 >= min) ans.add(el1);
        if (count2 >= min) ans.add(el2);

        ans.sort(Integer::compare);
        return ans;
    }
}


