package Arrays;

import static helper.ReverseAnArray.reverse;
import static helper.SwapInArray.swap2D;

public class RotateMatrixByNinetyDegrees {
    public static void rotate(int[][] matrix){
        for (int i = 0; i < matrix.length -1; i++) {
            for (int j = i+1; j < matrix[i].length                                                                        ; j++) {
                swap2D(matrix,i,j,j,i);
            }
        }
        for (int[] arr : matrix){
            reverse(arr);
        }
    }
}
