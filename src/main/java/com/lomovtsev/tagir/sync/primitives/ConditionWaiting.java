package com.lomovtsev.tagir.sync.primitives;

public class ConditionWaiting {
    
    volatile boolean content = false;
    
    public void waitForContent() {
        while (!content) {
            Thread.onSpinWait(); // used only if waiting for some microseconds
        }
        System.out.println("content has arrived");
    }
    
    boolean oldContent = false;
    
    public synchronized void waitForContentOld() {
        if (!oldContent) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("content has arrived");
    }
    public synchronized void deliverContent() {
        content = true;
        oldContent = true;
        notifyAll();
    }

    public static void main(String[] args) {
        var cc = new ConditionWaiting();
        
        var t = new Thread(() -> {
            try {
                System.out.println("start thread");
                Thread.sleep(5_000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            cc.deliverContent();
        });
        t.start();
        
//        cc.waitForContent();
        cc.waitForContentOld();
        System.out.println("finishing");
    }
}
