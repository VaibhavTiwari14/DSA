package helper;

public class SwapInArray {
    public static void swap(int[] array, int i , int j){
        array[i] = array[i] ^ array[j];
        array[j] = array[i] ^ array[j];
        array[i] = array[i] ^ array[j];
    }
    public static  void swap2D(int[][] array, int row1, int col1, int row2, int col2){
        array[row1][col1] = array[row1][col1] ^ array[row2][col2];
        array[row2][col2] = array[row1][col1] ^ array[row2][col2];
        array[row1][col1] = array[row1][col1] ^ array[row2][col2];
    }
}
