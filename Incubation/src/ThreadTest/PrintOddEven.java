package ThreadTest;

public class PrintOddEven {
    public static void main(String[] args) {
        OddEvenCalculation oddEvenCalculation = new OddEvenCalculation();
      Thread oddThread = new Thread(() ->{
              try{
                  oddEvenCalculation.printOdd();
        } catch (Exception e){

        }});
      Thread evenThread = new Thread(() ->{
          try{
              oddEvenCalculation.printEven();
          } catch (Exception e){}
      });

      oddThread.start();
      evenThread.start();
    }
}


