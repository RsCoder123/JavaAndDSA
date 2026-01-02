package DSA.TwoDArray;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class MergeKSortedArray {
    public static void main(String[] args) {
        int matrix [][] = {{1}, {2, 4, 6, 8}, {0, 9, 10, 11}};
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        List<Integer> output = new ArrayList<>();
        int k = matrix.length;
        for (int i = 0; i < k; ++i){
            if (matrix[i].length > 0){
                pq.add(new int[]{matrix[i][0], i, 0});
            }
        }

        while (!pq.isEmpty()){
            int[] top = pq.poll();
            int val = top[0];
            int i = top[1];
            int j = top[2];

            output.add(val);


            if (j + 1 < matrix[i].length){
                pq.add(new int[]{matrix[i][j + 1], i, j + 1});
            }
        }

    }
}
