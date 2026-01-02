package ThreadTest;

public class OddEvenCalculation {
    private int num =1;
    private final int limit = 10;
    boolean oddCheck = true;
    public synchronized void printOdd() throws InterruptedException{
       while(num <= limit){
           while(!oddCheck){
               wait();
           }
           System.out.println("odd : "+num);
           num++;
           oddCheck = false;
           notify();
       }
    }
    public synchronized void printEven() throws InterruptedException{
        while(num <= limit){
            while(oddCheck){
                wait();
            }
            System.out.println("even : "+num);
            num++;
            oddCheck = true;
            notify();
        }
    }
}
