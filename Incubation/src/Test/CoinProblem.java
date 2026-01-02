package Test;

public class CoinProblem {
    public static void main(String[] args) {
        int coinArray[] = {1,2,5};
        int amount = 13;
        int index = 0;
        int n = coinArray.length;
       int result =  findTheMinimumCoin(coinArray, amount,index,n);
        System.out.println("result : "+ result);
    }
    public static int findTheMinimumCoin(int [] coin, int amount,int index , int n){
        if(amount == 0){
            return 0;
        }
        if(index >= n){
            return Integer.MAX_VALUE-10000;
        }
        int take =Integer.MAX_VALUE;
        if(amount >= coin[index]) {
            take = 1 + findTheMinimumCoin(coin, amount - coin[index], index, n);
        }
        int notTake = findTheMinimumCoin(coin, amount ,index+1,n);
        return Math.min(take, notTake);
    }
}

//You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money.
//Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.
//You may assume that you have an infinite number of each kind of coin.
//
//Example 1:
//Input: coins = [1,2,5], amount = 11  Output: 3Explanation: 11 = 5 + 5 + 1

