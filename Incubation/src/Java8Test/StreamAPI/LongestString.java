package Java8Test.StreamAPI;

import java.util.Arrays;

public class LongestString {
    public static void main(String[] args) {
        String str[] = {"my","name","is","rahul"};
        String result = Arrays.stream(str).reduce((word1,word2) -> word1.length()> word2.length() ? word1 : word2)
                .get();
        System.out.println(result);
    }
}
