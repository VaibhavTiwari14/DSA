package Arrays;


import static helper.SwapInArray.swap;

// problem on Cyclic sort
public class MissingNumberInArray {
    public static int find(int[] array){
        int i = 0;
        while(i < array.length){
            if(array[i] != i && array[i] != array.length){
                swap(array,i, array[i]);
            }else {
                i++;
            }
        }
        for (int j = 0; j < array.length; j++) {
            if (array[j] != j) {
                return j;
            }
        }
        return array.length;
    }
}
