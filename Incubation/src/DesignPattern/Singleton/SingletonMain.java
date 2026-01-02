package DesignPattern.Singleton;

public class SingletonMain {
    public static void main(String args[]){
        SingletonClass singletonClass1= SingletonClass.getSingletonClass();
        SingletonClass singletonClass2= SingletonClass.getSingletonClass();
//        SingletonClass singletonClass1= SingletonClass.getSingletonClass();
//        SingletonClass singletonClass1= SingletonClass.getSingletonClass();
        System.out.println(singletonClass1.hashCode());
        System.out.println(singletonClass2.hashCode());

    }
}
