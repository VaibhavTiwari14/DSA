package Arrays;

import java.util.Arrays;

public class SetMatrixZeros {
    public static void betterSet(int[][] array){
        int[] row  = new int[array.length];
        int[] col = new int[array[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == 0){
                    row[i] = 1;
                    col[j] = 1;
                    break;
                }
            }
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = (row[i] | col[j]) == 0 ? 1 : 0;
            }
        }
    }

    public static void optimalSet(int[][] array) {
        int col0 = 1;
        int rows = array.length;
        int cols = array[0].length;
        // Step 1: Mark rows and columns
        for (int i = 0; i < rows; i++) {
            if (array[i][0] == 0) col0 = 0;
            for (int j = 1; j < cols; j++) {
                if (array[i][j] == 0) {
                    array[i][0] = 0;
                    array[0][j] = 0;
                }
            }
        }
        // Step 2: Apply zeroes
        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                if (array[i][0] == 0 || array[0][j] == 0) {
                    array[i][j] = 0;
                }
            }
        }
        // Step 3: Handle first row
        if (array[0][0] == 0) {
            Arrays.fill(array[0], 0);
        }
        // Step 4: Handle first column
        if (col0 == 0) {
            for (int i = 0; i < rows; i++) {
                array[i][0] = 0;
            }
        }
    }

}
