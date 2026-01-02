package Java8Test.StreamAPI;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindPair {
    public static void main(String[] args) {
        int arr[] = new int[]{1,2,3,4,5,6,7,8,9,10};
        int target = 10;
        List<String> collect = IntStream.range(0, arr.length).boxed()
                .flatMap(i -> IntStream.range(i + 1, arr.length).filter(j -> (arr[i] + arr[j]) == target)
                        .mapToObj(j -> "[" + arr[i] + "," + arr[j] + "]"))
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
