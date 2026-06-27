package ru.aston.hometask.module3.decorator;

public class SilencerDecorator extends WeaponDecorator {

	public SilencerDecorator(Weapon weapon) {
		super(weapon);
	}

	@Override
	public void fire() {
		System.out.print("декоратор глушителя: применен глушитель. ");
		super.fire();
	}

}
