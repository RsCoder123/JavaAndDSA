package Java8Test.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighest {
    public static void main(String[] args) {
        int arr[] = new int[]{2,4,11,5,7,12,9};
        Integer collect = Arrays.stream(arr).boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();
        System.out.println(collect);
    }
}
