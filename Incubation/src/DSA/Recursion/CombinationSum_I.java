package DSA.Recursion;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum_I {
    public static void main(String[] args) {
        int arr[] = {2,3,6,7};
        int target = 7;
        List<Integer> list = new ArrayList<>();
        combinationSum(0 , arr, target, list , 0);
    }
    public static void combinationSum(int ind , int arr[] , int target , List<Integer> list , int sum){
        if(sum == target){
            System.out.println(list);
            return;
        }
        if(sum > target || ind >= arr.length){
            return;
        }
        list.add(arr[ind]);
        combinationSum(ind , arr, target , list , sum+arr[ind]);
        list.remove(list.size()-1);
        combinationSum(ind+1 , arr, target , list, sum);
    }
}
