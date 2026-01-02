package DSA.DP;

public class UniquePath2 {
    public static void main(String[] args) {
        int arr[][] = {{0,1} ,{0,0}};
        int n = arr.length;
        int m = arr[0].length;
         int res =  solve(0 , 0 , n , m ,arr);
        System.out.println(res);
    }
    public static int solve(int i , int j , int n , int m ,int arr[][]){
        if(i == n-1 && j == m-1){
            return 1;
        }
        if(i >= n || j >= m)
            return 0;
        if(arr[i][j] == 1)
            return 0;
       return solve(i , j+1, n , m,arr) + solve(i+1 , j , n , m,arr);
    }
}
