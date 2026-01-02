package ThreadTest;

import java.util.concurrent.*;

public class FutureDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Future<Object> future = Executors.newSingleThreadExecutor().submit(()->{
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "hello world";
        });
        while(!future.isDone()){
            System.out.println("not done the task yet");
        }
        System.out.println("result : "+future.get());
    }
}
