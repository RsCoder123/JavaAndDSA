package DSA.Recursion;

import java.util.ArrayList;
import java.util.List;

public class SubSetSumI {
    public static void main(String[] args) {
        int arr []  = {3,1,2};
        List<Integer> list = new ArrayList<>();
        subsetSum(0, arr, 0 , list);
        System.out.println(list);
    }
    public static void subsetSum(int ind, int arr[], int sum , List<Integer> list){
        if(ind >= arr.length){
            list.add(sum);
            return;
        }
        subsetSum(ind+1 , arr , sum + arr[ind] , list);
        subsetSum(ind+1 , arr, sum , list);
    }
}
