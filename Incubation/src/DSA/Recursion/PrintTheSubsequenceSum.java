package DSA.Recursion;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class PrintTheSubsequenceSum {
    public static void main(String[] args) {
        int arr[] = {1,2,1,3,5};
        int k =8;
        List<Integer> list = new ArrayList<>();
        sumOfSubSequence(0,arr,list,0, k);
    }
    public static void sumOfSubSequence(int ind , int arr[] , List<Integer> list,int sum,int k){
        if(sum > k){
            return;
        }
        if(ind >= arr.length){
            if(sum == k)
            System.out.println(list);
            return;
        }
        list.add(arr[ind]);
        sumOfSubSequence(ind+1,arr,list,sum+arr[ind] , k);
        list.remove(list.size()-1);
        sumOfSubSequence(ind+1 , arr, list, sum , k);

    }
}
