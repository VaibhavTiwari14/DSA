package Arrays;

public class PrintSpiralMatrix {
    public static void print(int[][] array) {
        int left = 0, right = array[0].length - 1;
        int top = 0, bottom = array.length - 1;

        while (left <= right && top <= bottom) {
            for (int i = left; i <= right; i++) {
                System.out.print(array[top][i] + " ");
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                System.out.print(array[i][right] + " ");
            }
            right--;
            for (int i = right; i >= left; i--) {
                System.out.print(array[bottom][i] + " ");
            }
            bottom--;
            for (int i = bottom; i >= top; i--) {
                System.out.print(array[i][left] + " ");
            }
            left++;
        }
    }
}
