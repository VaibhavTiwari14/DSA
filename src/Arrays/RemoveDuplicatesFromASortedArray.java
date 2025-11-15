package Arrays;

public class RemoveDuplicatesFromASortedArray {
    public static void remove(int[] array){
        int i = 0 , j = 1;
        while(j < array.length){
            while(j < array.length && array[j] == array[i]) j++;
            if(j < array.length) array[++i] = array[j];
            j++;
        }
        for (int k = 0; k <= i; k++) {
            System.out.println(array[k]);
        }
    }
}
