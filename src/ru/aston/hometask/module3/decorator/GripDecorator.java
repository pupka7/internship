package ru.aston.hometask.module3.decorator;

public class GripDecorator extends WeaponDecorator {

	public GripDecorator(Weapon weapon) {
		super(weapon);
	}

	@Override
	public void fire() {
		System.out.print("декоратор рукоятки: применена рукоятка: отдача снижена на 20%. ");
		super.fire();
	}

}
