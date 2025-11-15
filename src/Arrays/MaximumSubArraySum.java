package Arrays;

//kadane's Algorithm -> whenever we get the currentSum < 0 maximum cant be found here make it 0

public class MaximumSubArraySum {
    public static int find(int[] array){
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int j : array) {
            sum += j;
            max = Math.max(sum, max);
            sum = Math.max(sum, 0);
        }
        return max;
    }
}
