package Arrays;

import java.util.ArrayList;
import java.util.List;

public class RearrangeArrayElementsBySign {
    public static void arrange(int[] array){
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        for(int i : array){
            if(i < 0){
                negatives.add(i);
            }else {
                positives.add(i);
            }
        }
        for (int i = 0; i < positives.size(); i++) {
            array[2*i] = positives.get(i);
            array[2*i+1] = negatives.get(i);
        }
    }

}
