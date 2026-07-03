package ru.aston.hometask.module4.task3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class PoolExecutor {
	private static volatile int STEP = 1;

	public static void start() {
		ExecutorService pool = Executors.newFixedThreadPool(2);

		pool.execute(() -> {
			while (true) {
				if (STEP % 2 == 1) {
					System.out.println("ПулПоток 1: 1");
					STEP++;
				}
				try {
					Thread.sleep(500);
				} catch (Exception e) {
				}
			}
		});

		pool.execute(() -> {
			while (true) {
				if (STEP % 2 == 0) {
					System.out.println("ПулПоток 2: 2");
					STEP++;
				}
				try {
					Thread.sleep(500);
				} catch (Exception e) {
				}
			}
		});
	}
}