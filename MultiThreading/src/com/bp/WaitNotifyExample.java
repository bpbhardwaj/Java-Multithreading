package com.bp;

public class WaitNotifyExample {
	public static void main(String[] args) throws InterruptedException {
		StringBuilder str = new StringBuilder();
		Object obj = new Object();
		Thread t1 = new Thread(new Runnable() {

			@Override
			public void run() {
				synchronized (str) {
					System.out.println(Thread.currentThread().getName() + " is going in wait state");
					try {
						str.wait();
						System.out.println(Thread.currentThread().getName() + " is going in Runnable state");
						System.out.println(Thread.currentThread().getName() + " is completed");
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		});
		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				synchronized (str) {
					System.out.println(Thread.currentThread().getName() + " is going in Runnable state");
					try {
						Thread.sleep(5000);
						System.out.println(Thread.currentThread().getName() + " is going in Notify");
						System.out.println(Thread.currentThread().getName() + " is completed");
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					try {
						Thread.sleep(5000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					str.notifyAll();
				}
			}
		});
		t1.start();
		t2.start();

	}
}