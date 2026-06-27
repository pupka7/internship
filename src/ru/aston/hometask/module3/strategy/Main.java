package ru.aston.hometask.module3.strategy;

public class Main {

	public static void main(String[] args) {
		Player player = new Player();
		player.pressFireButton();
		player.changeWeapon(new M416Strategy());
		player.pressFireButton();
		player.changeWeapon(null);
		player.pressFireButton();
		player.changeWeapon(new M24Strategy());
		player.pressFireButton();

	}

}
