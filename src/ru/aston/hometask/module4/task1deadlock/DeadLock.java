package ru.aston.hometask.module4.task1deadlock;

import java.util.concurrent.locks.ReentrantLock;

public class DeadLock {

	private static final ReentrantLock ACCOUNT_1 = new ReentrantLock();
	private static final ReentrantLock ACCOUNT_2 = new ReentrantLock();

	public static void start() {

		Runnable transaction1 = () -> {
			ACCOUNT_1.lock();
			try {
				System.out.println("Перевод1: Начал перевод со Счета1 и заблокировал его. Жду доступ к Счету2...");
				Thread.sleep(50);

				ACCOUNT_2.lock();
				try {
					System.out.println("Перевод1: Заблокировал оба счета. Деньги переведены со Счета1 на Счет2.");
				} finally {
					ACCOUNT_2.unlock();
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			} finally {
				ACCOUNT_1.unlock();
			}
		};

		Runnable transaction2 = () -> {
			ACCOUNT_2.lock();
			try {
				System.out.println("Перевод2: Начал перевод со Счета2 и заблокировал его. Жду доступ к Счету1...");
				Thread.sleep(50);

				ACCOUNT_1.lock();
				try {
					System.out.println("Перевод2: Заблокировал оба счета. Деньги переведены со Счета2 на Счет1.");
				} finally {
					ACCOUNT_1.unlock();
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			} finally {
				ACCOUNT_2.unlock();
			}
		};

		new Thread(transaction1).start();
		new Thread(transaction2).start();
	}
}
