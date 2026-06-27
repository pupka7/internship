package ru.aston.hometask.module3.strategy;

public class Player {

	private WeaponStrategy currentWeapon = new FistsStrategy();

	public void changeWeapon(WeaponStrategy newWeapon) {
		if (newWeapon == null)
			this.currentWeapon = new FistsStrategy();
		else
			this.currentWeapon = newWeapon;
		System.out.printf("Взял %s\n", currentWeapon.getClass().getSimpleName().replace("Strategy", ""));
	}

	public void pressFireButton() {
		currentWeapon.shoot();
	}
}
