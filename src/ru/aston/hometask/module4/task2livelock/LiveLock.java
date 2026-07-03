package ru.aston.hometask.module4.task2livelock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class LiveLock {

	private static final ReentrantLock ACCOUNT_1 = new ReentrantLock(true);
	private static final ReentrantLock ACCOUNT_2 = new ReentrantLock(true);

	public static void start() {
		Runnable transaction1 = () -> {
			while (true) {
				try {
					ACCOUNT_1.tryLock(1000, TimeUnit.MILLISECONDS);
				} catch (InterruptedException e) {
					throw new RuntimeException(e);
				}
				System.out.println("Перевод1: Начал перевод со Счета1 и заблокировал его. Жду доступ к Счету2...");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					throw new RuntimeException(e);
				}

				if (ACCOUNT_2.tryLock()) {
					System.out.println("Перевод1: Доступ к Счету2 получен.");
				} else {
					System.out.println("Перевод1: Не могу получить доступ к Счёту2, разблокировываю Счет1");
					ACCOUNT_1.unlock();
					continue;
				}
				System.out.println("Перевод1: Перевод со Счета1 на Счет2 завершен!");
				break;
			}
			ACCOUNT_2.unlock();
			ACCOUNT_1.unlock();
		};

		Runnable transaction2 = () -> {
			while (true) {
				try {
					ACCOUNT_2.tryLock(1000, TimeUnit.MILLISECONDS);
				} catch (InterruptedException e) {
					throw new RuntimeException(e);
				}
				System.out.println("Перевод2: Начал перевод со Счета2 и заблокировал его. Жду доступ к Счету1...");
				
				
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					throw new RuntimeException(e);
				}
				
				if (ACCOUNT_1.tryLock()) {
					System.out.println("Перевод2: Доступ к счету1 получен");
				} else {
					System.out.println("Перевод2: Не могу получить доступ к Счету1, разблокировываю Счет2");
					ACCOUNT_2.unlock();
					continue;
				}
				System.out.println("Перевод2: Перевод со Счета2 на Счет1 завершен!");
				break;
			}
			ACCOUNT_1.unlock();
			ACCOUNT_2.unlock();
		};
		
		new Thread(transaction1).start();
		new Thread(transaction2).start();
	}
}