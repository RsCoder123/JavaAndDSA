package SOLID.LSP;

abstract class FlyingBird{
    abstract void fly();
}

abstract class NonFlyingBird{
    abstract void doSomething();
}

class Eagle extends FlyingBird {
    @Override
    public void fly() { System.out.println("bird can fly"); }
    }

    class Ostrich extends NonFlyingBird {
        @Override
        public void doSomething() {
            System.out.println("bird will do something");
        }
    }
