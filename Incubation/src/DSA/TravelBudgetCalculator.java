package DSA;

import java.util.*;

public class TravelBudgetCalculator {

    public static void main(String[] args) {
        int numDaysInEachCity = 2;
        int totalBudget = 390;
        int max = 0;

        Map<String, List<Integer>> pricesPerCity = new LinkedHashMap<>();
        pricesPerCity.put("Paris", Arrays.asList(10, 20, 50, 80, 100, 20));
        pricesPerCity.put("LA", Arrays.asList(90, 10, 40, 90, 12, 11));
        pricesPerCity.put("Amsterdam", Arrays.asList(70, 20, 10, 30, 20, 80));
        PriorityQueue<Integer> pq= new PriorityQueue<>();

        List<Integer> expenditures = findAllPossibleExpenditures(
                numDaysInEachCity, totalBudget, pricesPerCity);

        for(Integer n : expenditures){
            if(n <= totalBudget && n > max){
                max = n;
            }
        }

        System.out.println("Possible expenditures: " + max);
    }

    public static List<Integer> findAllPossibleExpenditures(int numDays,
                                                            int totalBudget,
                                                            Map<String, List<Integer>> pricesPerCity) {

        List<String> cities = new ArrayList<>(pricesPerCity.keySet());
        List<List<Integer>> blocksPerCity = new ArrayList<>();

        // Build list of block-sums for each city
        for (String city : cities) {
            blocksPerCity.add(getBlockSums(pricesPerCity.get(city), numDays));
        }

        List<Integer> results = new ArrayList<>();
        backtrack(blocksPerCity, 0, 0, totalBudget, results);

        return results;
    }

    private static List<Integer> getBlockSums(List<Integer> prices, int numDays) {
        List<Integer> blockSums = new ArrayList<>();
        int start = 0;
        int end = 0;
        int sum = 0;
        while(start < prices.size()){
            sum += prices.get(start);
            if(start - end +1 == numDays ){
                blockSums.add(sum);
                sum -= prices.get(end);
                end++;
            }
            start++;
        }
        return blockSums;
    }

    private static void backtrack(List<List<Integer>> blocksPerCity,
                                  int cityIndex,
                                  int currentSum,
                                  int budget,
                                  List<Integer> results) {

        if (cityIndex == blocksPerCity.size()) {
            if (currentSum <= budget) {
                results.add(currentSum);
            }
            return;
        }

        for (int blockCost : blocksPerCity.get(cityIndex)) {
            if (currentSum + blockCost <= budget) {
                backtrack(blocksPerCity, cityIndex + 1, currentSum + blockCost, budget, results);
            }
        }
    }
}
