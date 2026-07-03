package ru.aston.hometask.module3.chainofresponsibility;

public class Scope4x implements AttachmentStrategy {
	@Override
	public String getName() {
		return "прицел 4x";
	}

	@Override
	public boolean applyTo(WeaponStrategy weapon) {
		if (weapon == null) {
			return false;
		}

		if (!weapon.hasScope()) {
			weapon.setScope(true);
			return true;
		}
		return false;
	}

}
