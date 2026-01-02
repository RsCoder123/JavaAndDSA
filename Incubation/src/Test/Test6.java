package Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test6 {
    public static void main(String[] args) {
        int number = 19191;
        Map<Integer , List<String>> map = new HashMap<>();
        map.put(1 , Arrays.asList("one", "elevon"));
        map.put(2 , Arrays.asList("two" , "twelve"));
        map.put(3 ,Arrays.asList("three" , "thirteen"));
        map.put(4 ,Arrays.asList("four" , "fourteen"));
        map.put(5 , Arrays.asList("five" , "fifteen"));
        map.put(6 , Arrays.asList("six" , "sixteen"));
        map.put(7, Arrays.asList("seven" , "seventeen"));
        map.put(8 , Arrays.asList("eight" , "eighteen"));
        map.put(9 , Arrays.asList("nine" , "nineteen"));
        map.put(10 , Arrays.asList("ten" , ""));

        Map<Integer , String> map1 = new HashMap<>();
        map1.put(1 , "ten");
        map1.put(2 , "twenty");
        map1.put(3 , "thirthy");
        map1.put(4 , "fourty");
        map1.put(5 , "fifty");
        map1.put(6 , "sixty");
        map1.put(7, "seventy");
        map1.put(8 , "eighty");
        map1.put(9 , "ninty");

        int count = 1;
        String str = "";
        int previus = 0;
        String previousString= "";


        //11111
        while(number > 0){
            int reminder = number % 10;
            if(count ==1) {
                str = str + map.get(reminder).get(0);
                previus = reminder;
            }

            else if( count == 2) {
                if(reminder == 1){
                    String sec = map.get(previus).get(1);
                    str =  sec;
                } else str =  map1.get(reminder)+ " " + str;
            } else if( count == 3) {
                str = map.get(reminder).get(0) +" " + "hundred" + " "+str;
            } else if( count == 4) {
                previousString = str;
                previus = reminder;
                str = map.get(reminder).get(0)+" " + "thousent" + " "+str;

            } else if( count == 5) {
                if(reminder ==1 && previus == 1){
                    str = map.get(previus).get(1)+ " "+ "thousent" + " " +previousString;
                }else if(previus == 0){
                    str = map1.get(reminder)+" "+ "thousent"+ " " +previousString;
                }
                else {
                    str = map1.get(reminder)+ " " +map.get(previus).get(0)+ "thousent"+ " " +previousString;
                }
            }
            number = number /10;
            count++;
         //11111

        }
        System.out.println(str);
    }


}
