package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class SalaryCount {
    public static void main(String args[]){
       List<Integer> salaryList = Arrays.asList(3000,5000,1000,2000,8000,10000);
        int arr[] = new int[]{3000,5000,1000,2000,8000,10000};
        //Stream<Integer> stream = (Stream<Integer>) Arrays.stream(arr);
        long salaryCount = salaryList.stream()
                .filter(salary -> salary > 3000)
                .count();
        System.out.println(salaryCount);
    }
}
