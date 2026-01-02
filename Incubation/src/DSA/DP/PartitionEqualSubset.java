package DSA.DP;

public class PartitionEqualSubset {
    public static void main(String[] args) {
        int arr [] = {1,5,11,5};
        int sum= 0;
        for(int  i=0;i<arr.length ; i++){
            sum += arr[i];
        }
        if(sum%2==1)
            return;
        int target = sum/2;
        //solve(0 , 0 , )
    }
}
