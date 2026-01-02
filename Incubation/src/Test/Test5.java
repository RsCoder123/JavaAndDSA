package Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test5 {
    public static void main(String[] args) {
        int a = 231311;
        String str = String.valueOf(a);
        char ch[] = str.toCharArray();
        int calculate[] = new int[10];
        for(int i = 0; i< ch.length ;i++){
            int index = ch[i] - '0';
            calculate[index]++;
        }
        for(int i=0;i<calculate.length ;i++){
            if(calculate[i] >0){
                System.out.println(i + " "+ calculate[i]);
            }
        }

    }
//    public static Map<String, Long> countTheFrequency(int number){
//
//    }
}
