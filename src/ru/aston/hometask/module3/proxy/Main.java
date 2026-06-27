package ru.aston.hometask.module3.proxy;

public class Main {

	public static void main(String[] args) {

		Shooter myWeapon = new WeaponProxy("M416");
		myWeapon.fire();
		myWeapon.fire();
		myWeapon.fire();
		myWeapon.fire();
		myWeapon.fire();
		myWeapon.fire();
		myWeapon.fire();
	}

}
