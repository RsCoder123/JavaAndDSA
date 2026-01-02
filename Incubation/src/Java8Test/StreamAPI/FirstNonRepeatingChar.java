package Java8Test.StreamAPI;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String str1 = "abazcdnnb";
        String nonRepeating =  Arrays.stream(str1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream()
                .filter(s->s.getValue() ==1).findFirst()
                .get().getKey();
          System.out.println(nonRepeating);
    }
}
