package ru.aston.hometask.module3.proxy;

public class RealWeapon implements Shooter {

	private final String weaponName;

	public RealWeapon(String weaponName) {
		this.weaponName = weaponName;
	}

	@Override
	public void fire() {
		System.out.println("реальный класс оружия " + weaponName + ": выпущена пуля");
	}
}
