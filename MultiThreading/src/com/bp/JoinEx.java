package com.bp;

public class JoinEx {
	public static void main(String[] args) throws InterruptedException {
		String str="";
		Thread t=new Thread(new JoinRun("Bhanu"));
		t.start();
		Thread t1=new Thread(new Runnable() {
			
			@Override
			public void run() {
				try {
					synchronized(str){
					t.join();
					}
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("shriji");
				
			}
		});
		Thread t2=new Thread(new Runnable() {
			@Override
			public void run() {
				synchronized (str) {
					System.out.print("SB");
				}
				System.out.println();
				// TODO Auto-generated method stub
				
			}
		});
		t1.start();
		t2.start();
		
	}
}

class JoinRun implements Runnable {
	String str;

	public JoinRun(String str) {
		super();
		this.str = str;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(str);
	}
}