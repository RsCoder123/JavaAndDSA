package Test;

import java.util.HashMap;
import java.util.Map;

public class Tesr3 {
    public static void main(String[] args) {
       int nums[] ={1,3,1,7};
       int []queries = {1,3,2,4};
       int x = 1;
        int res[] = new int[nums.length];
        Map<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(int i =0;i<nums.length;i++){
            if(map.containsKey(x) && map.get(x) >= queries[i]){
                res[i] = queries[i];
            } else {
                res[i] = -1;
            }
        }
        for(int i =0;i<res.length ;i++){
            System.out.println(res[i]);
        }
    }
}
