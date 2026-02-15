package com.bp;

public class Sleep_InteruptedEx {

	public static void main(String[] args) {
		Thread t=new Thread(new Run1(),"ThreadEx");
		t.start();
		System.out.println(Thread.currentThread().getName());
		t.interrupt();
		System.out.println(t.isInterrupted()+":::::");
		System.out.println(t.isInterrupted()+":::::");
	}
}

class Run1 implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		try {
			System.out.println(Thread.interrupted());
			Thread.sleep(100000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("My thread running");
		
	}
	
}