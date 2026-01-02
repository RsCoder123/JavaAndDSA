package DSA.SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class MinimumSubstring {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        String  result = minWindow(s ,t);
        System.out.println(result);
    }
    public static String minWindow(String s, String t) {
        int start = 0;

        Map<Character,Integer> charMap = new HashMap<>();
        int targetlength = t.length();
        int[] index = {0 , Integer.MAX_VALUE};
        for(char ch : t.toCharArray()){
            charMap.put(ch , charMap.getOrDefault(ch , 0)+1);
        }
        for(int end = 0 ;end < s.length();end++){
            char ch = s.charAt(end);
            if(charMap.containsKey(ch) && charMap.get(ch) > 0){
                targetlength--;
            }
            charMap.put(ch , charMap.getOrDefault(ch , 0) -1);
            //ADOBECODEBANC    ADOBEC
            if(targetlength == 0){
                while(true){

                    if(charMap.containsKey(s.charAt(start)) && charMap.get(s.charAt(start))== 0){
                        break;
                    }
                    charMap.put(s.charAt(start) , charMap.getOrDefault(s.charAt(start) ,0 )+1);
                    start++;
                }
                if(end - start < index[1] - index[0]){
                    index[0] = start;
                    index[1] = end;
                }
                charMap.put(s.charAt(start) , charMap.getOrDefault(s.charAt(start) ,0 )+1);
                targetlength++;
                start++;
            }
        }
      return index[1] ==Integer.MAX_VALUE ? "" :s.substring(index[0] , index[1]+1);
    }
}
