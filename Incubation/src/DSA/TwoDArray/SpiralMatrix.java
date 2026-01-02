package DSA.TwoDArray;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void main(String[] args) {
        int matrix[][] = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int  d = 0;
        int row = matrix.length;
        int col = matrix[0].length;
        int top = 0;
        int down = row-1;
        int left = 0;
        int right = col-1;
        List<Integer> list = new ArrayList<>();
        while(top <= down && left <= right){
            if(d == 0 ) {
                for (int i = left; i <= right; i++) {
                    list.add(matrix[left][i]);
                }
                top++;
                d = 1;
            } else if( d == 1){
                for (int i = top; i <= down; i++) {
                    list.add(matrix[i][right]);
                }
                right--;
                d = 2;
            } else if( d == 2){
                for (int i = right; i >= left; i--) {
                    list.add(matrix[down][i]);
                }
                down--;
                d = 3;
            } else if(d == 3){
                for (int i = down; i >= top; i--) {
                    list.add(matrix[i][left]);
                }
                left++;
                d =0;
            }
        }
        System.out.println(list);
    }
}
