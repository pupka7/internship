package ru.aston.hometask.module4.task3;

public class Main {

	public static void main(String[] args) {
		new Atomic().start();

		new PoolExecutor().start();

		new Semaphores().start();
	}

}
