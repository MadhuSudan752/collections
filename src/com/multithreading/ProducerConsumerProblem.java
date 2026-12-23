package com.multithreading;

class Resource {
	int i = 0;
	boolean status = false;

	synchronized public void put(int i) throws InterruptedException {
		if (status) {
			wait();
		}

		this.i = i;
		System.out.println("PUT : " + i);
		status = true;
		notify();
	}

	synchronized public void get() throws InterruptedException {
		if (!status) {
			wait();
		}

		System.out.println("GET : " + i);
		status = false;
		notify();
	}
}

class Producer implements Runnable {
	Resource r;

	public Producer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();
	}

	@Override
	public void run() {

		int i = 0;
		while (true) {
			try {
				r.put(i++);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

class Consumer implements Runnable {
	Resource r;

	public Consumer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");
		t.start();
	}

	@Override
	public void run() {
		while (true) {
			try {
				r.get();
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class ProducerConsumerProblem {

	public static void main(String[] args) {

		Resource r = new Resource();
		Producer p = new Producer(r);
		Consumer c = new Consumer(r);

	}

}
