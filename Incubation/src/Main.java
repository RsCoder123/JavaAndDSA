import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    String res = longestPrefix("level");
        System.out.println(res);
    }
   // l le lev leve
    public static String longestPrefix(String s) {
        Set<String> map = new HashSet<>();
        String str = "";
        for(int i =0;i<s.length()-1;i++){
            str += s.charAt(i);
            map.add(str);
        }
        System.out.println(map);
        String res="";
        String str1 ="";
        for(int i = s.length()-1;i>=1;i--){

            str1 = s.charAt(i) + str1;
            System.out.println("str1 : "+str1);
            if(map.contains(str1)){
                res = str1;
            }
        }
        return res;
    }
}