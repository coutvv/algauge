package com.lomovtsev.alguage;

import java.util.concurrent.*;

public class TestFuture {
    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Future<String> resFuture = executorService.submit(() -> {
            Thread.sleep(1_000);
            return "fuck you!";
        });

        try {
            var result = resFuture.get(500, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (TimeoutException e) {
            var secondTry = resFuture.get(1_000, TimeUnit.MILLISECONDS);
            System.out.println(secondTry);
        }
        executorService.shutdown();
    }


}
