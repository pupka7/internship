package ru.aston.hometask.module3.chainofresponsibility;

import java.util.ArrayList;
import java.util.List;

public class Player {
	private final WeaponSlotContainer slot1 = new WeaponSlotContainer("Слот 1");
	private final WeaponSlotContainer slot2 = new WeaponSlotContainer("Слот 2");
	private final BackpackContainer backpack = new BackpackContainer();

	private final List<ContainerStrategy> lootChain = new ArrayList<>();

	public Player() {
		lootChain.add(slot1);
		lootChain.add(slot2);
		lootChain.add(backpack);
	}

	public void equipToSlot1(WeaponStrategy weapon) {
		this.slot1.setWeapon(weapon);
	}

	public void equipToSlot2(WeaponStrategy weapon) {
		this.slot2.setWeapon(weapon);
	}

	public void autoPickUp(AttachmentStrategy item) {
		if (item == null) {
			System.out.println("Ошибка: попытка подобрать null предмет");
			return;
		}

		for (ContainerStrategy container : lootChain) {
			if (container.tryReceive(item)) {
				return;
			}
		}
	}
}
