package Arrays;

public class MajorityElementInAnArray {
    public static int find(int[] array){
        int probableWinner = array[0];
        int count = 0;
        for(int i : array){
            if(i == probableWinner){
                count++;
            }else{
                count--;
            }
            if (count == 0){
                probableWinner = i;
                count = 1;
            }
        }
        return probableWinner;
    }
}
