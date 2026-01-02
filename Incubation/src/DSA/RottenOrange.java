package DSA;

import java.util.LinkedList;
import java.util.Queue;

public class RottenOrange {
    public static void main(String[] args) {
        int matrix[][] = { {2,1,1} , {1,1,0} , {0,1,1}};
       int result =  findTheRottenOranges(matrix);
        System.out.println("result : "+result);
    }
    public static int findTheRottenOranges(int matrix[][]){
        int max = 0;
        int dirX[] = {1,-1, 0, 0 } ;
        int dirY[] = {0 ,0 ,-1, 1};
        Queue<int[]> queue = new LinkedList<>();
        for(int i =0; i< matrix.length ;i++){
            for(int j = 0;j< matrix[0].length ; j++){
                if(matrix[i][j] == 2){
                    queue.add(new int[]{i , j , 0});
                }
            }
        }


        while(!queue.isEmpty()) {
            int arr[] = queue.poll();
            int level = arr[2];
            if(level > max){
                max = level;
            }
            for(int i =0; i<=3;i++){
                int xDir = arr[0] + dirX[i];
                int yDir = arr[1] + dirY[i];
                if(xDir >= 0 && yDir >= 0 && xDir < matrix.length && yDir < matrix[0].length && matrix[xDir][yDir] == 1 ){
                    matrix[xDir][yDir] = 2;
                    queue.add(new int[]{xDir , yDir , level +1});
                }
            }

        }

        for(int i =0; i< matrix.length ;i++){
            for(int j = 0;j< matrix[0].length ; j++){
                if(matrix[i][j] == 1){
                   return -1;
                }
            }
        }
        return max;

    }
}





//class Pair{
//    int x;
//    int y;
//    int count;
//    Pair(int x , int y , int count){
//        this.x = x;
//        this.y = y;
//        this.count = count;
//    }
//
//}
