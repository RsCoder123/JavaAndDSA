package DSA.DP;

import java.util.Arrays;

public class GridPath {
    public static void main(String[] args) {
        int m = 3;
        int n = 7;
        int dp[][] = new int[m][n];
        for(int i =0; i<dp.length ;i++){
            Arrays.fill(dp[i] , -1);
        }
      int res =   solve(0 , 0 , m , n ,dp );
        System.out.println(res);
    }
    public static int solve(int x , int  y , int m , int n, int dp[][]){
        if(x == m-1 && y == n-1)
            return 1;
        if(x >= m || y >= n )
            return 0;
        if(dp[x][y] != -1){
            return dp[x][y];
        }
       return dp[x][y] =  solve(x, y +1, m , n ,dp ) + solve(x+1, y , m , n ,dp);

    }
}
