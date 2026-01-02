package DesignPattern.FactoryPattern;

public class FactoryMain {
    public static void main(String args[]){
        Computer computer = FactoryDesignPattern.getFactory("Cloud");
        System.out.println(computer.toString());
    }
}
