package ru.aston.hometask.module3.chainofresponsibility;

public interface WeaponStrategy {
	String getName();

	boolean hasScope();

	void setScope(boolean hasScope);
}
