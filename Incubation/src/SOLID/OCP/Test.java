package SOLID.OCP;


interface IAreaCalculator {
    double area();
}

class Square implements IAreaCalculator{
    @Override
    public double area(){
        System.out.println("Calculating area for Square");
        return 0.0;
    }
}

class Circle implements IAreaCalculator{
    @Override
    public double area(){
        System.out.println("Calculating area for Circle");
        return 0.0;
    }
}
