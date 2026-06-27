package ru.aston.hometask.module3.chainofresponsibility;

public class WeaponSlotContainer implements ContainerStrategy {
	private final String slotName;
	private WeaponStrategy weapon;

	public WeaponSlotContainer(String slotName) {
		this.slotName = slotName;
	}

	public void setWeapon(WeaponStrategy weapon) {
		this.weapon = weapon;
	}

	@Override
	public boolean tryReceive(AttachmentStrategy attachment) {
		if (weapon == null || weapon == null) {
			return false;
		}

		if (attachment.applyTo(weapon)) {
			System.out.printf("[%s] На %s установлен %s.\n", slotName, weapon.getName(), attachment.getName());
			return true;
		}

		return false;
	}

}
