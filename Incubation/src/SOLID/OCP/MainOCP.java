package SOLID.OCP;

public class MainOCP {
    public static void main(String args[]){
        IAreaCalculator ac = new Circle();
        ac.area();
        IAreaCalculator ac1 = new Square();
        ac1.area();
    }
}
