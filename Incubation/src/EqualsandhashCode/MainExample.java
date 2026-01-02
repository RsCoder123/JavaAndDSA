package EqualsandhashCode;

import java.util.HashMap;

public class MainExample {
    public static void main(String[] args) {
        Person p1 = new Person("rahul",30);
        Person p2 = new Person("rahul",30);
        System.out.println("print equals : "+p1.equals(p2));
        System.out.println("print hashcode : "+p1.hashCode()+" "+p2.hashCode());

        String str = "rahul";
        String str1 = new String("rahul");
        HashMap<String,Integer> map = new HashMap<>();
        map.put(str,1);
        map.put(str1,2);
        System.out.println(map);
    }
}
