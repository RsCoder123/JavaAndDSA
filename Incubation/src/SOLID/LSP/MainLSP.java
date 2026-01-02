package SOLID.LSP;

public class MainLSP {
    public static void main(String args[]){

        /*
        abstract class Bird{
        abstract void fly();
        }

        class Eagle extends Bird {
        @Override
        public void fly() { // some implementation }
        }

        class Ostrich extends Bird {
        @Override
        public void fly() { // dummy implementation }
        }
         */
        FlyingBird fly = new Eagle();
        fly.fly();
        NonFlyingBird nonFlyingBird = new Ostrich();
        nonFlyingBird.doSomething();
        }
    }

