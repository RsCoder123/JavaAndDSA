package EqualsandhashCode;

import java.util.HashMap;
import java.util.Map;

public final class ImmutableClassExample {
    private String name;
    private int age;
    private HashMap<Integer,Integer> metaData;

    public ImmutableClassExample(String name, int age, HashMap<Integer, Integer> metaData) {
        this.name = name;
        this.age = age;
        HashMap<Integer,Integer> tempData = new HashMap<>();
        for(Map.Entry<Integer,Integer> map : metaData.entrySet()){
            tempData.put(map.getKey(),map.getValue());
        }
        this.metaData = tempData;

    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public HashMap<Integer, Integer> getMetaData() {
        HashMap<Integer,Integer> tempData = new HashMap<>();
        for(Map.Entry<Integer,Integer> map : metaData.entrySet()){
            tempData.put(map.getKey(),map.getValue());
        }
        return tempData;
    }

    @Override
    public String toString() {
        return "ImmutableClassExample{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", metaData=" + metaData +
                '}';
    }
}
