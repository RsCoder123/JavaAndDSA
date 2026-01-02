package Java8Test.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestMultiplecase {
    public static void main(String[] args) {
        String str = "abaccdnn";
        List<String> list = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(s->s.getValue() >1)
                .map(s-> s.getKey()).collect(Collectors.toList());
      //  System.out.println(list);

        //first non repeating chracter in the given string
        String str1 = "abazcdnnb";
       String nonRepeating =  Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                        .entrySet().stream()
                        .filter(s->s.getValue() ==1).findFirst()
                        .get().getKey();
     //  System.out.println(nonRepeating);

       //find the second highest number in an array
        int arr[] = new int[]{2,4,11,5,7,12,9};
        Integer collect = Arrays.stream(arr).boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();
        System.out.println(collect);

    }
}
