package ru.aston.hometask.module3.decorator;

public abstract class WeaponDecorator implements Weapon {

	protected final Weapon decoratedWeapon;

	public WeaponDecorator(Weapon weapon) {
		if (weapon == null) {
			System.out.println("ошибка выстрела: оружие null");
		}
		this.decoratedWeapon = weapon;
	}

	@Override
	public void fire() {
		if (decoratedWeapon != null) {
			decoratedWeapon.fire();
		} else {
			System.out.println("ошибка выстрела: нет оружия");
		}
	}
}
