package ru.aston.hometask.module3.decorator;

public class Main {

	public static void main(String[] args) {
		Weapon myWeapon = new BaseWeapon("M416");
		myWeapon.fire();
		myWeapon = new GripDecorator(myWeapon);
		myWeapon.fire();
		myWeapon = new SilencerDecorator(myWeapon);
		myWeapon.fire();
		Weapon nullWeapon = new GripDecorator(null);
		nullWeapon.fire();
		Weapon namelessWeapon = new BaseWeapon(null);
		namelessWeapon.fire();
	}

}
