package Arrays;

// for any row R and column C R-1( C )C-1 combination

public class PascalsTriangle {
  public static long findWithRowAndColumn(int n, int r){ // this is ncr formula in O(n)
      long res = 1L;
      for (int i = 0; i < r; i++) {
          res = res * (n-i);
          res /= (i+1);
      }
      return res;
  }

  public static void printRow(int n){
      long ans = 1L;
      System.out.print(ans+" ");
      for (int i = 1; i < n; i++) {
          ans *= n-i;
          ans/=i;
          System.out.print(ans+" ");
      }
  }
}
