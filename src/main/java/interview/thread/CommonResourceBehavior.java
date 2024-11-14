package interview.thread;

import java.util.List;
import java.util.stream.Stream;

public class CommonResourceBehavior {
    public static void main(String[] args) throws InterruptedException {
        CommonResource commonResource = new CommonResource();
        List<Thread> threads = Stream.generate(() -> new Thread(new Runner(commonResource)))
                .limit(1000)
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
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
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
