package DesignPattern.FactoryPattern;

public class FactoryDesignPattern {
    public static Computer getFactory(String type){
        if(type.equals("pc"))
            return new PC("8core","8gb","256gb");
        else if(type.equals("server")){
            return new Server("8core","16gb","512gb");
        }
        return null;
    }
}
