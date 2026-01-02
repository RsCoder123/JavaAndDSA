package DSA.Recursion;

import java.util.ArrayList;
import java.util.List;

public class PrintAllSubsequences {
    public static void main(String[] args) {
        int arr[] = {3,1,2};
        List<Integer> list = new ArrayList<>();
        findSubsequesnce(0,arr,list);
    }
    public static void findSubsequesnce(int ind , int arr[] , List<Integer> list){
        if(ind >= arr.length){
            System.out.println(list);
            return;
        }
        list.add(arr[ind]);
        findSubsequesnce(ind+1,arr, list);
        list.remove(list.size()-1);
        findSubsequesnce(ind+1 , arr, list);
    }
}
