package Java8Test.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PrintDuplicate {
    public static void main(String[] args) {
        String str = "abaccdnn";
        List<String> list = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(s->s.getValue() >1)
                .map(s-> s.getKey()).collect(Collectors.toList());
          System.out.println(list);
    }
}
