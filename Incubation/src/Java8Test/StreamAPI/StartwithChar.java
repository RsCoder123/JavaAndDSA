package Java8Test.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StartwithChar {
    public static void main(String[] args) {
        int arr[] = new int[]{4,5,11,3,1,18,9};
        List<String> collect = Arrays.stream(arr).boxed()
                .map(s -> s + "")
                .filter(s -> s.startsWith("1")).collect(Collectors.toList());
        System.out.println(collect);

    }
}
