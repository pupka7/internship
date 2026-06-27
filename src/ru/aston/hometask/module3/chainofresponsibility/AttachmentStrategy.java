package ru.aston.hometask.module3.chainofresponsibility;

public interface AttachmentStrategy {
	String getName();

	boolean applyTo(WeaponStrategy weapon);
}
