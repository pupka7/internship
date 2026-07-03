package ru.aston.hometask.module4.task3;

import java.util.concurrent.atomic.AtomicInteger;

public class Atomic {
	private static final AtomicInteger STEP = new AtomicInteger(1);

	public static void start() {

		Runnable task1 = () -> {
			while (true) {
				if (STEP.get() % 2 == 1) {
					System.out.println("AtomicПоток1: 1");
					STEP.incrementAndGet();
				}
				try {
					Thread.sleep(500);
				} catch (Exception e) {
				}
			}
		};

		Runnable task2 = () -> {
			while (true) {
				if (STEP.get() % 2 == 0) {
					System.out.println("AtomicПоток2: 2");
					STEP.incrementAndGet();
				}
				try {
					Thread.sleep(500);
				} catch (Exception e) {
				}
			}
		};

		new Thread(task1).start();
		new Thread(task2).start();
	}
}
