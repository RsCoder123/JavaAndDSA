package DSA;

import java.util.PriorityQueue;

public class FindDuplicate {
    public static void main(String[] args) {
        int arr[] = {1,3,4,2};
//        boolean b[] = new boolean[arr.length + 1];
//        for(int i =0;i<arr.length ;i++){
//            if(b[arr[i]]){
//                System.out.println(arr[i]);
//                return;
//            }
//            b[arr[i]] = true;
//        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i =0;i<arr.length;i++){
            pq.add(arr[i]);
        }
        System.out.println(pq.peek());

    }
}
