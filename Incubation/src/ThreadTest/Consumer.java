package ThreadTest;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable{
    BlockingQueue<Integer> blockingQueue;
    Consumer(BlockingQueue<Integer> blockingQueue){
        this.blockingQueue = blockingQueue;
    }
    @Override
    public void run() {
        try{
            while(true){
                Integer val = blockingQueue.take();
                System.out.println("Consumed: " + val);
                Thread.sleep(800);
            }
        } catch (Exception e){

        }

    }
}
