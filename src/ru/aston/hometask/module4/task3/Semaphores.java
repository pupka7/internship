package ru.aston.hometask.module4.task3;

import java.util.concurrent.Semaphore;

public class Semaphores {
	private static final Semaphore SEMAPHORE_1 = new Semaphore(1);
	private static final Semaphore SEMAPHORE_2 = new Semaphore(0);

	public static void start() {

		Runnable task1 = () -> {
			try {
				while (true) {
					SEMAPHORE_1.acquire();
					System.out.println("SemaphoreПоток1: 1");
					Thread.sleep(500);
					SEMAPHORE_2.release();
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		};

		Runnable task2 = () -> {
			try {
				while (true) {
					SEMAPHORE_2.acquire();
					System.out.println("SemaphoreПоток2: 2");
					Thread.sleep(500);
					SEMAPHORE_1.release();
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		};

		new Thread(task1).start();
		new Thread(task2).start();
	}
}