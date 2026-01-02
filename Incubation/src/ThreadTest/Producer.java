package ThreadTest;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable{
    BlockingQueue<Integer> blockingQueue;
    Producer(BlockingQueue<Integer> blockingQueue){
        this.blockingQueue = blockingQueue;
    }

    Integer val = 0;
    @Override
    public void run() {
    try{
        while(true){
            System.out.println("Produced: " + val);
            blockingQueue.put(val);
            val++;
            Thread.sleep(500);
        }
    } catch (InterruptedException e) {
        System.out.println("Exception in thread : "+Thread.currentThread().getName());
    }
    }
}
