package Arrays;
import java.util.ArrayList;
import java.util.List;
public class UnionOfTwoSortedArray {
    public static List<Integer> find(int[] arr, int[] brr) {
        List<Integer> list = new ArrayList<>();
        int i = 0 , j = 0;
        while(i < arr.length && j < brr.length){
            if(arr[i] <= brr[j]){
                list.add((arr[i++]));
            }else{
                list.add(brr[j++]);
            }
        }
        while(i < arr.length) {
            list.add(arr[i++]);
        }
        while(j < brr.length){
            list.add(brr[j++]);
        }
        return list;
    }

}
