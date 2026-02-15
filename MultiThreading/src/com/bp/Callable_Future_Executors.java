package com.bp;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class Callable_Future_Executors {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		CallableEx c=new CallableEx(0);
		usingSingleThreadExecutor(c);
		usingFixedThreadExecutor(new CallableEx(0));
		usingCacheThreadExecutor(c);
		usingFutureTaskAndExecutors(c);
		usingFutureTaskAndThread(c);
	}
	private static void usingSingleThreadExecutor(Callable c) throws InterruptedException, ExecutionException {
		ExecutorService ex= Executors.newSingleThreadExecutor();
		Future<Integer> f=ex.submit(c);
		Future<Integer> f1=ex.submit(c);
		Future<Integer> f2=ex.submit(c);
		System.out.println(Thread.currentThread().getName()+" before callable result");
		System.out.println(f.get());
		System.out.println(Thread.currentThread().getName()+" after callable result");
	}
	private static void usingFixedThreadExecutor(Callable<Integer> c) throws InterruptedException, ExecutionException {
		ExecutorService ex= Executors.newFixedThreadPool(5);
		Future<Integer> f=ex.submit(c);
		Future<Integer> f1=ex.submit(c);
		Future<Integer> f2=ex.submit(c);
		Future<Integer> f3=ex.submit(c);
		Future<Integer> f4=ex.submit(c);
		Future<Integer> f5=ex.submit(c);
		
		System.out.println(Thread.currentThread().getName()+" before callable result");
		System.out.println(f.get());
		System.out.println(Thread.currentThread().getName()+" after callable result");
	}
	private static void usingCacheThreadExecutor(Callable c) throws InterruptedException, ExecutionException {
		ExecutorService ex= Executors.newCachedThreadPool();
		Future<Integer> f=ex.submit(c);
		Future<Integer> f1=ex.submit(c);
		Future<Integer> f2=ex.submit(c);
		System.out.println(Thread.currentThread().getName()+" before callable result");
		System.out.println(f.get());
		System.out.println(Thread.currentThread().getName()+" after callable result");
	}
	private static void usingFutureTaskAndExecutors(Callable c) throws InterruptedException, ExecutionException {
		FutureTask<Integer> ft=new FutureTask<Integer>(c);
		ExecutorService ex= Executors.newSingleThreadExecutor();
		ex.submit(ft);
		System.out.println(Thread.currentThread().getName()+" before callable result");
		System.out.println(ft.get());
		System.out.println(Thread.currentThread().getName()+" after callable result");
	}
	private static void usingFutureTaskAndThread(Callable c) throws InterruptedException, ExecutionException {
		FutureTask<Integer> ft=new FutureTask<Integer>(c);
		Thread t=new Thread(ft);
		t.start();
		System.out.println(Thread.currentThread().getName()+" before callable result");
		System.out.println(ft.get());
		System.out.println(Thread.currentThread().getName()+" after callable result");
	}
}

class CallableEx implements Callable<Integer> {
	int i;

	public CallableEx(int i) {
		this.i = i;
	}

	@Override
	public Integer call() throws Exception {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName() + "In call method");
		Thread.sleep(5000);
		return i;
	}
}