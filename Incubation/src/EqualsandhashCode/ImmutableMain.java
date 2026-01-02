package EqualsandhashCode;

import java.util.HashMap;

public class ImmutableMain {
    public static void main(String[] args) {
        ImmutableClassExample immutableClassExample = new ImmutableClassExample("rahul",23,new HashMap<>());
        System.out.println(immutableClassExample.toString());
    }
}
