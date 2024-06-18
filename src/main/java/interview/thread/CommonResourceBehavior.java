package interview.thread;

import java.util.List;
import java.util.stream.Stream;

public class CommonResourceBehavior {
    public static void main(String[] args) throws InterruptedException {
        CommonResource commonResource = new CommonResource();
//        for (int i = 0; i < 10; i++) {
//            Thread thread =);
//            thread.start();
//        }
        List<Thread> threads = Stream.generate(() -> new Thread(new Runner(commonResource))).limit(1000)
                .peek(Thread::start)
                .toList();
        for (Thread t : threads) {
            t.join();
        }
        try {
            Thread.sleep(1000);
            System.out.println(commonResource.get());
        } catch (InterruptedException e) {
            // NOP
        }

    }
    static class Runner implements Runnable {

        private CommonResource commonResource;

        public Runner(CommonResource commonResource) {
            this.commonResource = commonResource;
        }

        @Override
        public void run() {
            commonResource.increment();
        }
    }

    static class CommonResource {

        private int x = 0;

        public void increment() {
            x++;
        }

        public int get() {
            return x;
        }
    }
}
