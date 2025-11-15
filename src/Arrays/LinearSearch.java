package Arrays;

public class LinearSearch {
    public static int search(int[] array, int k){
        for(int i = 0 ; i < array.length ; i++){
            if(array[i] == k){
                return i;
            }
        }
        return -1;
    }
}
