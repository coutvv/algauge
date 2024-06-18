package interview.thread;

public class ThreadBehavior {
    public static void main(String[] args) throws InterruptedException {
        var runner = new Runner();
        Thread thread = new Thread(runner);
        runner.thread = thread;
        thread.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            // NOP
        }
        thread.interrupt();
        System.out.println("End!");
    }

    private static class Runner implements Runnable {
        volatile Thread thread;

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(999);
                    System.out.println("Live!");
                } catch (InterruptedException e) {
                    System.out.println("Interrupted!");
                    Thread.currentThread().interrupt();
                }

            }
            System.out.println("I have go out");
        }
    }
}
