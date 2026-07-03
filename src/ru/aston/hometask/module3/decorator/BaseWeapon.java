package ru.aston.hometask.module3.decorator;

public class BaseWeapon implements Weapon {
	private final String name;

	public BaseWeapon(String name) {
		this.name = (name != null) ? name : "стандартное оружие";
	}

	@Override
	public void fire() {
		System.out.println("оружие: " + name + ": выпущена пуля");
	}
}
