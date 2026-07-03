package ru.aston.hometask.module3.chainofresponsibility;

public class Main {

	public static void main(String[] args) {
		Player player = new Player();
		AttachmentStrategy scope1 = new Scope4x();
		player.autoPickUp(scope1);
		WeaponStrategy m416 = new M416Strategy();
		player.equipToSlot1(m416);
		AttachmentStrategy scope2 = new Scope4x();
		player.autoPickUp(scope2);
		AttachmentStrategy scope3 = new Scope4x();
		player.autoPickUp(scope3);
		WeaponStrategy m24 = new M24Strategy();
		player.equipToSlot2(m24);
		AttachmentStrategy scope4 = new Scope4x();
		player.autoPickUp(scope4);
		AttachmentStrategy scope5 = new Scope4x();
		player.autoPickUp(scope5);
		player.autoPickUp(null);
	}
}
