package ru.aston.hometask.module3.proxy;

public class WeaponProxy implements Shooter {

	private final RealWeapon realWeapon;
	private int ammoCount = 5;

	public WeaponProxy(String weaponName) {
		this.realWeapon = new RealWeapon(weaponName);
	}

	@Override
	public void fire() {
		if (ammoCount <= 0) {
			System.out.println("прокси класс: выстрел заблокирован: в магазине нет патронов");
			return;
		}

		ammoCount--;
		System.out.println("прокси класс: патрон потрачен, осталось: " + ammoCount);
		realWeapon.fire();
	}
}
