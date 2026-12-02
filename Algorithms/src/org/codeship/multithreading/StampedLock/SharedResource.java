package org.codeship.multithreading.StampedLock;

import java.util.concurrent.locks.StampedLock;

public class SharedResource {

    StampedLock lock =  new StampedLock();
    int num = 10;

    public void producer() {
        long stamp = lock.tryOptimisticRead();
        try {
            System.out.println("Taken optimistic lock");
            //doing some updated work
            num = 11;
            Thread.sleep(5000);
            if(lock.validate(stamp)) {
                System.out.println("Updated num value successfully");
                System.out.println("updated num from producer() method- " + num);
            } else {
                System.out.println("Doing rollback from producer() method");
                //do rollback
                num = 10;
                System.out.println("rolled back and original num value- " + num);
            }
        } catch (Exception e) {
            //
        }
        //we do not need to unlock it because no lock is taken
    }

    public void consumer() {
        long stamp = lock.writeLock();
        System.out.println("Write lock acquired by : " + Thread.currentThread().getName());
        try {
            System.out.println("Performing some work through consumer() method");
            //code section should be for read & write purpose only
            num = 9;
            System.out.println("Updated num from consumer method- " + num);
        } catch (Exception e) {
            //
        } finally {
            lock.unlockWrite(stamp);
            System.out.println("Write lock released by: " + Thread.currentThread().getName());
        }
    }

}
