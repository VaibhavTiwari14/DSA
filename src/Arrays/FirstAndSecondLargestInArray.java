package Arrays;

public class FirstAndSecondLargestInArray {
    public static int findSecond(int[] array){
        int largest = array[0];
        int secondLargest = Integer.MIN_VALUE;
        for(int i : array){
            if(i > largest){
                secondLargest = largest;
                largest = i;
            }else if(i < largest && i > secondLargest){
                secondLargest = i;
            }
        }
        return secondLargest;
    }
    public static int findFirst(int[] array){
        int max = Integer.MIN_VALUE;
        for(int i : array){
            if(max < i){
                max = i;
            }
        }
        return max;
    }
}
