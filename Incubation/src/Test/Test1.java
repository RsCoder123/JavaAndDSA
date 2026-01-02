package Test;

import java.util.HashMap;
import java.util.Map;
import java.util.PrimitiveIterator;
import java.util.PriorityQueue;

public class Test1 {
    public static void main(String[] args) {
        int nums[] ={9,9,8,8,8,7,6,6,6,6};
        int k =2;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+1);
            } else {
                map.put(nums[i] ,1);
            }
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.sec - b.sec);
        for (Map.Entry<Integer,Integer> m : map.entrySet()){
            pq.add(new Pair(m.getKey(), m.getValue()));
            if(pq.size() > k){
                pq.remove();
            }
        }
        while(!pq.isEmpty()){
            System.out.println(pq.peek().first);
            pq.remove();
        }
    }
}

class Pair{
    int first;
    int sec ;
    Pair(int first , int sec){
        this.first = first;
        this.sec = sec;
    }
}
