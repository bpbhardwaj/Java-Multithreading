package com.bp;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureEx {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		Callable<Integer> c = new CallableEx(0);
		ExecutorService es = Executors.newCachedThreadPool();
		CompletableFuture<Integer> cf = CompletableFuture.supplyAsync(() -> {
			System.out.println(Thread.currentThread().getName()+" underprocess.");
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName()+" completed.");
			
			return 0;
		});
		CompletableFuture<Void> cf1 = CompletableFuture.runAsync(() -> {
			System.out.println(Thread.currentThread().getName()+" underprocess");
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(Thread.currentThread().getName()+" completed");
		});
		System.out.println(cf.get());
		System.out.println(Thread.currentThread().getName()+" completing execution");
	}
}
