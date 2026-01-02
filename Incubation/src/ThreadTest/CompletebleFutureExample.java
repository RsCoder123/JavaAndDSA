package ThreadTest;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class CompletebleFutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> completableFuture =CompletableFuture.supplyAsync(() -> "hello")
                .thenApply(hello -> hello + " world");
        System.out.println(completableFuture.get());
    }
}
