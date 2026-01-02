package DSA.DP;

public class MinimumPathSum {
    public static void main(String[] args) {
        int arr[][] = {{1,3,1},{1,5,1},{4,2,1}};
        int n = arr.length;
        int m = arr[0].length;
        int res = solve(0 , 0 , n , m, arr);
        System.out.println(res);
    }

    public static int solve(int i , int j , int n , int m , int arr[][]) {
     if(i == n-1 && j == m -1)
         return arr[i][j];
     if(i >= n || j >= m)
         return Integer.MAX_VALUE;
      return arr[i][j] + Math.min(solve(i , j+1 , n , m, arr) , solve(i+1 , j , n , m, arr));
    }
}
