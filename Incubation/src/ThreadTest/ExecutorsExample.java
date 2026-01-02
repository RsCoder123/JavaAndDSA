package ThreadTest;

import java.util.concurrent.*;

public class ExecutorsExample {
    public static void main(String args[]) {
        ExecutorService executorService = new ThreadPoolExecutor(2,
                4, 10,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(2),
                Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardOldestPolicy());
        for (int i = 1; i <= 5; i++) {
            executorService.submit(()->{
                try {
                    Thread.sleep(5000);
                } catch (Exception e){
                    System.out.println("intruption excetion");
                }
                System.out.println("Thread process by : "+Thread.currentThread().getName());
            });
        }
        executorService.shutdown();
    }
}
