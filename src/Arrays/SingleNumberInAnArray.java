package Arrays;

// xor of same number gives zero

public class SingleNumberInAnArray {
    public static int find(int[] array){
        int result = 0;
        for(int i : array){
            result ^= i;
        }
        return result;
    }
}
