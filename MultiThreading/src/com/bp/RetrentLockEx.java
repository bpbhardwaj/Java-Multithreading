package com.bp;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class RetrentLockEx {
	private static String str;

	public static void main(String[] args) {
		ReentrantLock lock = new ReentrantLock();
		Condition cond=lock.newCondition();

		Thread producer = new Thread(new Runnable() {
			@Override
			public void run() {
				// TODO Auto-generated method stub
				lock.lock();
				try {
					System.out.println(Thread.currentThread().getName()+" is in progress");
					String nstr = "Bhanu";
					str = nstr;
					cond.signal(); 
					System.out.println(Thread.currentThread().getName()+" is completed");
				} finally {
					lock.unlock();
				}
			}
		});
		Thread consumer = new Thread(new Runnable() {
			@Override
			public void run() {
				// TODO Auto-generated method stub
				lock.lock();
				try {
					System.out.println(Thread.currentThread().getName()+" is in progress");
					System.out.println(str);
					cond.await();
					System.out.println(str);
					System.out.println(Thread.currentThread().getName()+" is in completed");
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} finally {
					lock.unlock();
				}
			}
		});
		consumer.start();
		producer.start();
		
	}
}
