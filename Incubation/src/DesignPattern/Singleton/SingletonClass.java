package DesignPattern.Singleton;

//public class SingletonClass {
//    public static SingletonClass singletonClass;
//    private SingletonClass(){
//
//    }
//    public static SingletonClass getSingletonClass(){
//        if(singletonClass == null){
//            singletonClass = new SingletonClass();
//        }
//        return singletonClass;
//    }
//}

public class SingletonClass {
    public static volatile SingletonClass singletonClass;
    private SingletonClass(){

    }
    public static SingletonClass getSingletonClass(){
        if(singletonClass == null){
            synchronized ((SingletonClass.class)){
                if(singletonClass == null){
                    singletonClass = new SingletonClass();
                }
            }
        }
        return singletonClass;
    }
}

