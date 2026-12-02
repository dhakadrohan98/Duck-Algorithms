package org.codeship.multithreading.classlevel.objectlevel.lock;

public class SharedResource {

    boolean isAvailable = false;
    static boolean isInsideStaticSynchronizedMethod = false;

    //Restrict more than 1 thread created using same object to use this method
    public synchronized void producer() {
        System.out.println("Lock acquired by: " + Thread.currentThread().getName());
        //do some work
        isAvailable = true;
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            //
        }
        System.out.println("Lock is released by " + Thread.currentThread().getName());
    }

    //restrict more than 1 object's thread to use this method
    public void doSomeTask() {
        synchronized(SharedResource.class) {
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
            //do some work
            isAvailable = true;
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                //
            }
            System.out.println("Lock is released by " + Thread.currentThread().getName());
        }
    }

    public synchronized static void performTask() {
        synchronized(SharedResource.class) {
            System.out.println("Lock acquired by: " + Thread.currentThread().getName());
            //do some work
            isInsideStaticSynchronizedMethod = true;
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                //
            }
            System.out.println("Lock is released by " + Thread.currentThread().getName());
        }
    }

}
