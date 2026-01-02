package SOLID.ISP;

public class MainISP {
    public static void main(String args[]) {
        IVolumeCalculator b = new Cube();
       double cube =  b.calculateVolume();
        IAreaCalculator a = new Square();
       double squre=  a.calculateArea();
       System.out.println("cube valume :"+cube +" squre area :"+squre);



    }
}
